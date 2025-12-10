package io.github.dutianze.yotsuba_grpc;

import io.github.dutianze.yotsuba_grpc.proto.TextProcessorGrpc.TextProcessorBlockingStub;
import io.github.dutianze.yotsuba_grpc.proto.TokenizeReply;
import io.github.dutianze.yotsuba_grpc.proto.TokenizeRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

  @Autowired
  private TextProcessorBlockingStub textProcessorBlockingStub;

  @GetMapping("/hello")
  public String hello(String name)  {
    return "===>" + name;
  }

  @GetMapping("/process")
  public String textProcess(String txt)  {
    TokenizeRequest tokenizeRequest = TokenizeRequest.newBuilder().setText(txt).build();
    TokenizeReply tokenizeReply = textProcessorBlockingStub.tokenize(tokenizeRequest);
    return tokenizeReply.toString();
  }
}
