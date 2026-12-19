package com.example.openai;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

public class Main {
  public static void main(String[] args) {
    OpenAIClient client = OpenAIOkHttpClient.builder().apiKey(System.getenv("OPENAI_API_KEY")).build();

    String prompt = "";

    var params = ChatCompletionCreateParams.builder().model("gpt-6-luna").addUserMessage(prompt).build();
    var completion = client.chat().completions().create(params);
    System.out.println(completion.choices().get(0).message().content().orElse(""));

    client.close();
  }
}
