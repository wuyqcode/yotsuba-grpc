package io.github.dutianze.yotsuba_grpc;

import io.github.dutianze.yotsuba_grpc.proto.TextProcessorGrpc;
import org.apache.coyote.UpgradeProtocol;
import org.apache.coyote.http2.Http2Protocol;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.tomcat.TomcatConnectorCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.grpc.client.GrpcChannelFactory;

@SpringBootApplication
public class YotsubaGrpcApplication {

  @Value("${server.port}")
  private int port;

  public static void main(String[] args) {
    SpringApplication.run(YotsubaGrpcApplication.class, args);
  }

  @Bean
  public TomcatConnectorCustomizer customizer() {
    return (connector) -> {
      for (UpgradeProtocol protocol : connector.findUpgradeProtocols()) {
        if (protocol instanceof Http2Protocol http2Protocol) {
          http2Protocol.setOverheadWindowUpdateThreshold(0);
        }
      }
    };
  }

  @Bean
  TextProcessorGrpc.TextProcessorBlockingStub stub(GrpcChannelFactory channels) {
    String address = "localhost:" + port;
    System.out.println("gRPC connecting to: " + address);

    return TextProcessorGrpc.newBlockingStub(channels.createChannel(address));
  }

}
