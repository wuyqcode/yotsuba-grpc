package io.github.dutianze.yotsuba_grpc.server;

import com.atilika.kuromoji.ipadic.neologd.Token;
import io.github.dutianze.yotsuba_grpc.config.Constant;
import io.github.dutianze.yotsuba_grpc.proto.TextProcessorGrpc;
import io.github.dutianze.yotsuba_grpc.proto.TokenizeReply;
import io.github.dutianze.yotsuba_grpc.proto.TokenizeRequest;
import io.grpc.stub.StreamObserver;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class TextProcessorService extends TextProcessorGrpc.TextProcessorImplBase {

  private static final Logger logger = LoggerFactory.getLogger(TextProcessorService.class);

  @Override
  public void tokenize(TokenizeRequest request, StreamObserver<TokenizeReply> responseObserver) {
    String text = request.getText();

    logger.info("Received tokenize request: {}", text);

    List<Token> kuromojiTokens = Constant.TOKENIZER.tokenize(text);

    TokenizeReply.Builder reply = TokenizeReply.newBuilder();
    for (Token kt : kuromojiTokens) {
      String[] features = kt.getAllFeaturesArray();

      io.github.dutianze.yotsuba_grpc.proto.Token grpcToken =
          io.github.dutianze.yotsuba_grpc.proto.Token.newBuilder()
              .setSurface(kt.getSurface())
              .setKnown(kt.isKnown())
              .setReading(kt.getReading())
              .build();

      reply.addTokens(grpcToken);
    }

    responseObserver.onNext(reply.build());
    responseObserver.onCompleted();
  }
}
