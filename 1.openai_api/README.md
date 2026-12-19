# 민원 분류 실습

`Main.java`에서 프롬프트를 작성해 `data/complaints.txt`의 민원 10건을 담당 부서로 분류해 보세요.

```bash
./gradlew :1.openai_api:run
```

Java 21과 OpenAI Java SDK는 Gradle에서 설정합니다. API 키는 프로젝트 루트 `.env`의 `OPENAI_API_KEY` 항목 또는 환경 변수에서 읽습니다.
