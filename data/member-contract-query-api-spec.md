# 회원 계약 조회 API 명세서

## 기능 설명

회원 ID로 해당 회원이 보유한 보험 계약 목록을 조회한다. 현재 데이터 모델에는 별도의 회원 엔티티가 없으므로 `Contract.customerId`를 기준으로 계약을 찾는다.

## Endpoint

- 메서드: `GET`
- 경로: `/api/customers/{customerId}/contracts`
- 성공 상태 코드: `200 OK`

## 입력

### Path parameter

| 이름 | 타입 | 필수 | 설명 |
|---|---|---:|---|
| `customerId` | `long` | 예 | 계약 목록을 조회할 회원 ID |

요청 본문은 없다.

## 출력

해당 회원의 계약 목록을 배열로 반환한다. 계약 항목은 현재 `Contract` 모델의 필드를 따른다.

```json
[
  {
    "id": 1001,
    "customerId": 1,
    "basePremium": 100000,
    "years": 5,
    "preferredCustomer": true,
    "status": "ACTIVE"
  }
]
```

일치하는 계약이 없으면 빈 배열(`[]`)을 반환한다.

## 비즈니스 규칙

- `Contract.customerId`가 요청의 `customerId`와 일치하는 계약만 반환한다.
- 계약 상태와 관계없이 해당 회원의 모든 계약을 반환한다.
- 현재 모델에는 별도의 회원 정보가 없으므로, 빈 결과만으로 회원의 존재 여부를 구분하지 않는다.
- 결과 순서는 보장하지 않는다.

## 예외 처리

| 상황 | 상태 코드 | 응답 |
|---|---:|---|
| `customerId`가 숫자가 아니거나 경로 형식이 잘못됨 | `400 Bad Request` | 오류 정보 |
| 해당 회원의 계약이 없음 | `200 OK` | 빈 배열 `[]` |

