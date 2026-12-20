# Quarkus MCP Streamable HTTP adder

Quarkus와 Quarkiverse MCP Server로 `add(first, second)` 도구를 제공하는 MCP 서버입니다. Streamable HTTP로 MCP 요청을 받고 기본 엔드포인트는 `http://localhost:8080/mcp`입니다.

## 실행

개발 모드로 실행합니다.

```bash
./gradlew :5.mcp-quarkus-adder:quarkusDev
```

일반 JVM 실행 파일을 만들고 실행합니다.

```bash
./gradlew :5.mcp-quarkus-adder:build
java -jar 5.mcp-quarkus-adder/build/quarkus-app/quarkus-run.jar
```

MCP 클라이언트에서 Streamable HTTP 전송을 선택하고 다음 URL로 연결합니다.

```text
http://localhost:8080/mcp
```

노출되는 도구는 `add`이며 `first`, `second` 정수를 받아 합계를 반환합니다.

## 네이티브 실행 파일

GraalVM 또는 Mandrel 설치 후 다음 명령으로 네이티브 실행 파일을 빌드할 수 있습니다.

```bash
./gradlew :5.mcp-quarkus-adder:build -Dquarkus.native.enabled=true
```
