# 회원 계약 변경 API 명세서

## 기능 설명

회원이 보유한 계약의 상태를 변경한다. 현재 `Contract` 모델에서 변경 대상으로 삼을 수 있는 계약 정보는 `status`이며, 별도 회원 엔티티 없이 계약의 `customerId`로 소유 관계를 확인한다.

## Endpoint

- 메서드: `PATCH`
- 경로: `/api/customers/{customerId}/contracts/{contractId}/status`
- 성공 상태 코드: `200 OK`

## 입력

### Path parameter

| 이름 | 타입 | 필수 | 설명 |
|---|---|---:|---|
| `customerId` | `long` | 예 | 계약 소유 회원 ID |
| `contractId` | `long` | 예 | 상태를 변경할 계약 ID |

### Request body

```json
{
  "status": "SUSPENDED"
}
```

허용 상태는 `ACTIVE`, `SUSPENDED`이다.

## 출력

변경된 계약 정보를 반환한다.

```json
{
  "id": 1001,
  "customerId": 1,
  "basePremium": 100000,
  "years": 5,
  "preferredCustomer": true,
  "status": "SUSPENDED"
}
```

## 비즈니스 규칙

- `contractId`에 해당하는 계약이 존재하고, 계약의 `customerId`가 경로의 `customerId`와 일치해야 한다.
- `status`는 `ACTIVE` 또는 `SUSPENDED`만 허용한다.
- 요청한 상태가 현재 상태와 같으면 기존 계약 정보를 그대로 반환한다.
- 상태 변경은 해당 계약 한 건에만 적용한다.
- 상태가 `SUSPENDED`인 계약은 기존 보험료 조회 API의 정책에 따라 보험료를 조회할 수 없다.

## 예외 처리

| 상황 | 상태 코드 | 응답 |
|---|---:|---|
| 계약 ID가 존재하지 않거나 회원 소유 계약이 아님 | `404 Not Found` | 오류 정보 |
| `status`가 누락되었거나 `ACTIVE`, `SUSPENDED` 이외의 값임 | `400 Bad Request` | 오류 정보 |
| Path parameter 형식이 잘못됨 | `400 Bad Request` | 오류 정보 |

