# Insurance Premium API

보험 계약의 기본 보험료와 계약 조건에 따른 할인 금액을 계산하는 Spring Boot REST API.

## 실행 환경

- JDK 21
- Gradle Wrapper 8.14.3 (`./gradlew`)
- Spring Boot 3.3.5
- 외부 데이터베이스 불필요: 계약 데이터는 인메모리로 제공한다.

이 프로젝트는 REST API 실습용이며 MCP 서버나 MCP 클라이언트는 구성하지 않는다. SpringDoc은 API 문서와 Swagger UI를 제공하는 용도다.

## 기술 스택

- Spring Boot Web
- SpringDoc OpenAPI 2.6.0
- JUnit 5

## 주요 기능
- 계약 ID 기반 보험료 조회
- 계약 기간 및 고객 유형에 따른 할인 계산
- 계약 상태에 따른 보험료 조회 제한

## 실행

저장소 루트에서 실행한다. 애플리케이션은 기본 포트 `8080`을 사용한다.

```bash
./gradlew :2.context:bootRun
```

테스트 실행:

```bash
./gradlew :2.context:test
```

## API

### GET /

브라우저에서 애플리케이션 루트 주소를 열면 `Hello World!`를 반환한다.

### GET /api/contracts/{id}/premium

활성 계약의 보험료와 할인율을 조회한다.

```bash
curl http://localhost:8080/api/contracts/1001/premium
```

응답 예시:
```json
{
  "contractId": 1001,
  "premium": 88000,
  "discountPercent": 12
}
```

존재하지 않는 계약은 404, 비활성 계약은 400을 반환한다.

## 할인 정책
- 계약 기간이 5년 이상이면 10% 할인
- 우량 고객이면 5% 할인
- 할인율은 합산하되 최대 12%까지 적용
- 활성(ACTIVE) 계약만 보험료 조회 가능

## 프로젝트 구조
```text
src/main/java/com/shinhan/lab02/
  InsuranceApplication.java
  Contract.java
  ContractRepository.java
  DiscountPolicy.java
  PremiumService.java
  PremiumController.java
src/test/java/com/shinhan/lab02/
  PremiumServiceTest.java
```

## 개발 시 참고
- 현재 구현은 인메모리 계약 데이터 기반이다.
- 보험료는 정수 단위로 계산한다.
- 할인 정책 변경 시 기존 계약 유형에 대한 테스트를 확인한다.

## OpenAPI / Swagger UI

애플리케이션을 실행한 후 아래 주소에서 API 명세를 확인하고 요청을 실행할 수 있다.

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- OpenAPI YAML: http://localhost:8080/v3/api-docs.yaml

Codespaces에서는 전달된 포트 8080의 브라우저 주소 뒤에 위 경로를 붙인다.
각 실습은 독립 실행하며, 동시에 실행할 때는 서로 다른 서버 포트를 사용한다.

## JUnit 5 테스트 환경

테스트는 이 실습의 `src/test/java`에 작성한다. `spring-boot-starter-test`와 JUnit Platform을 사용한다. Gradle 테스트 보고서: `2.context/build/reports/tests/test/index.html`.
