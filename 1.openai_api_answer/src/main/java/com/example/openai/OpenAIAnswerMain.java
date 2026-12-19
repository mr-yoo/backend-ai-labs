package com.example.openai;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import java.nio.file.Files;
import java.nio.file.Path;

public class OpenAIAnswerMain {
  public static void main(String[] args) throws Exception {
    String complaints = Files.readString(Path.of("data/complaints.txt"));
    String prompt =
        """
        고객 민원마다 담당 부서를 하나씩 분류해 주세요.
        부서: 보험금 심사팀, 계약 관리팀, 수납 관리팀, 소비자 보호팀, 기타 상담팀
        민원 ID와 담당 부서를 탭으로 구분해 한 줄씩만 답하세요.

        민원:
        %s
        """.formatted(complaints);

    OpenAIClient client = OpenAIOkHttpClient.builder().apiKey(System.getenv("OPENAI_API_KEY")).build();
    var params =
        ChatCompletionCreateParams.builder().model("gpt-6-luna").addUserMessage(prompt).build();
    var completion = client.chat().completions().create(params);
    System.out.println(completion.choices().get(0).message().content().orElse(""));
    client.close();
  }
}
