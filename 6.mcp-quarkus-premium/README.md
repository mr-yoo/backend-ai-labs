# Quarkus MCP Streamable HTTP aggregator

Quarkus와 Quarkiverse MCP Server로 `calculate_premium(age, gender)` 도구를 제공하는 MCP 서버입니다. Streamable HTTP 기본 엔드포인트는 `http://localhost:8080/mcp`입니다.

## 실행

```bash
./gradlew :6.mcp-quarkus-aggregator:quarkusDev
```

MCP 클라이언트에서 Streamable HTTP 전송을 선택하고 `http://localhost:8080/mcp`에 연결합니다. 노출되는 `calculate_premium` 도구는 가입 나이와 성별을 바탕으로 월 보험료를 계산합니다.

다른 Quarkus MCP 서버도 기본 포트 8080을 사용한다면 포트를 분리해 실행할 수 있습니다.

```bash
./gradlew :6.mcp-quarkus-aggregator:quarkusDev -Dquarkus.http.port=8081
```

## 패키징

```bash
./gradlew :6.mcp-quarkus-aggregator:build
java -jar 6.mcp-quarkus-aggregator/build/quarkus-app/quarkus-run.jar
```
