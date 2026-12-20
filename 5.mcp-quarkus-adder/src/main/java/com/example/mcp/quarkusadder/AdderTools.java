package com.example.mcp.quarkusadder;

import io.quarkiverse.mcp.server.Tool;
import io.quarkiverse.mcp.server.ToolArg;

public class AdderTools {

  @Tool(name = "add", description = "두 숫자를 더한다.")
  public String add(
      @ToolArg(description = "첫 번째 정수") int first, @ToolArg(description = "두 번째 정수") int second) {
    return Integer.toString(first + second);
  }
}
