# Apache 로그 분석 보고서

## 요약

LogHub의 `Apache_2k.log` 2,000줄 가운데 단독 `[error]` 표식이 있는 595줄을 분석했다. 오류의 대부분은 Apache와 Tomcat 연동에 쓰이는 `mod_jk` 작업자 초기화 상태 기록이다. `workerEnv in error state`가 541건으로 가장 많고, `mod_jk child init 1 -2` 12건과 `jk2_init() Can't find child ... in scoreboard` 12건도 관찰됐다. `/var/www/html/` 디렉터리 인덱스 접근 거부는 32건이다.

이 로그만으로 서비스 중단이나 고객 영향, 복구 여부를 판단할 수 없다. `mod_jk`와 Apache 자식 프로세스 간 상태 불일치 가능성이 있어 보이지만, 원인을 확정할 설정·프로세스·애플리케이션 로그는 제공되지 않았다.

## 영향

- `workerEnv`의 오류 상태 기록이 6~10 범위에서 반복되어, Apache 자식 작업자 또는 `mod_jk` 연동 상태에 문제가 있었을 가능성이 있다.
- `scoreboard`에서 자식을 찾지 못했다는 기록과 디렉터리 인덱스 접근 거부가 각각 확인된다.
- 오류 로그만으로 실제 요청 실패 수, 영향받은 URL이나 사용자, 장애 지속 시간, 이후 정상화 여부를 확인할 수 없다. 특히 디렉터리 인덱스 거부는 서버 규칙에 따른 의도된 차단일 수도 있다.

## 타임라인

| 시각(로그 기준) | 관찰 내용 |
| --- | --- |
| 2005-12-04 04:47:44 | `workerEnv in error state 6` 최초 관찰. |
| 2005-12-04 04:52:15 | `workerEnv in error state 7` 관찰 시작. |
| 2005-12-04 05:15:09 | 디렉터리 인덱스 접근 거부 최초 관찰. |
| 2005-12-04 06:20:46 | `workerEnv in error state 8` 관찰 시작. |
| 2005-12-04 06:51:26 | `workerEnv in error state 9` 관찰 시작. |
| 2005-12-04 06:46:34–2005-12-05 04:14:00 | `workerEnv in error state 10` 5건. |
| 2005-12-04 17:43:08 | `scoreboard` 자식 조회 실패 기록 발생. |
| 2005-12-04 17:43:12 | `mod_jk child init 1 -2` 기록 발생. 같은 초에 여러 기록이 있어 자식 초기화 또는 상태 전환 구간일 가능성이 있다. |
| 2005-12-05 07:57:02–11:06:52 | `scoreboard` 자식 조회 실패 기록이 다시 나타남. |
| 2005-12-05 19:15:57 | 분석 대상에서 마지막 `[error]` 시각. 이 시각 이후 복구됐는지는 확인할 수 없다. |

## 반복 오류 유형

| 오류 유형 | 건수 | 최초–최종 시각 |
| --- | ---: | --- |
| `mod_jk child workerEnv in error state 6` | 369 | 2005-12-04 04:47:44 – 2005-12-05 19:15:57 |
| `mod_jk child workerEnv in error state 7` | 101 | 2005-12-04 04:52:15 – 2005-12-05 18:27:37 |
| `mod_jk child workerEnv in error state 8` | 44 | 2005-12-04 06:20:46 – 2005-12-05 14:01:48 |
| 디렉터리 인덱스 접근 거부 | 32 | 2005-12-04 05:15:09 – 2005-12-05 19:14:09 |
| `mod_jk child workerEnv in error state 9` | 20 | 2005-12-04 06:51:26 – 2005-12-05 16:40:06 |
| `mod_jk child init 1 -2` | 12 | 2005-12-04 17:43:12 – 2005-12-05 11:06:52 |
| `mod_jk child workerEnv in error state 10` | 5 | 2005-12-04 06:46:34 – 2005-12-05 04:14:00 |
| `jk2_init() Can't find child ... in scoreboard` | 12 | 2005-12-04 17:43:08 – 2005-12-05 11:06:52 |

정규화된 오류 패턴은 총 19종이다. 위 표는 모두 포함하며, `scoreboard` 항목은 메시지에 포함된 자식 식별자만 달라지는 12개 단건 패턴을 합산했다.

## 대표 로그

```text
L2   [Sun Dec 04 04:47:44 2005] [error] mod_jk child workerEnv in error state 6
L26  [Sun Dec 04 04:52:15 2005] [error] mod_jk child workerEnv in error state 7
L132 [Sun Dec 04 05:15:09 2005] [error] [client 222.166.160.184] Directory index forbidden by rule: /var/www/html/
L785 [Sun Dec 04 17:43:08 2005] [error] jk2_init() Can't find child 1566 in scoreboard
L796 [Sun Dec 04 17:43:12 2005] [error] mod_jk child init 1 -2
```

## 원인 평가

**가능성 높은 가설(확신도: 낮음~중간):** 반복되는 `workerEnv` 오류와 `scoreboard` 자식 조회 실패, 초기화 오류의 조합은 Apache 자식 프로세스 생명주기와 `mod_jk` 작업자 상태 사이의 불일치 또는 초기화 실패를 시사한다. 프로세스 재시작·종료 타이밍, Apache/`mod_jk` 설정 호환성, Tomcat 연동 상태를 점검할 근거가 된다.

다만 로그는 상태 오류를 보여줄 뿐 근본 원인을 특정하지 않는다. 백엔드 Tomcat 장애, 설정 문제, 프로세스 자원 부족, 버그 중 무엇인지는 이 데이터만으로 구분할 수 없다. 디렉터리 인덱스 거부는 별개의 접근 제어 이벤트로, `mod_jk` 오류와 직접 연결할 근거가 없다.

## 권장 확인 사항

1. 같은 시간대의 Tomcat 로그와 Apache 전체 로그에서 작업자 연결 실패, 재시작, 종료, 크래시 기록을 대조한다.
2. Apache 자식 프로세스 상태와 scoreboard, `mod_jk` worker 설정 및 Apache·`mod_jk` 버전 호환성을 확인한다.
3. 오류 시각의 요청 접근 로그와 상태 코드를 대조해 실제 5xx 응답, 연결 실패, 영향 URL이 있었는지 확인한다.
4. `/var/www/html/` 경로의 접근 정책과 디렉터리 인덱스 설정이 의도된 것인지 확인한다.

## 분석 범위와 한계

- 원본: [LogHub Apache_2k.log](https://github.com/logpai/loghub/blob/master/Apache/Apache_2k.log)
- 원본 2,000줄 중 독립된 `[error]` 표식이 포함된 595줄을 분석했다. 시각 범위는 2005-12-04 04:47:44부터 2005-12-05 19:15:57까지다.
- 반복 패턴은 정규화된 메시지별로 집계했으며, 대표 로그는 원본 줄 번호와 함께 표시했다.
- 이 자료에는 요청 성공/실패 지표, 사용자 영향, 백엔드 로그, 배포·재시작 이력이 없어 영향 범위·원인·복구 여부를 확정할 수 없다.
