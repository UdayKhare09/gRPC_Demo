package dev.uday.grpc_demo.config;

import dev.uday.grpc_demo.service.GreeterService;
import io.grpc.Server;
import io.grpc.netty.NettyServerBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
@Component
public class GrpcServerRunner {
    private static final Logger logger = LoggerFactory.getLogger(GrpcServerRunner.class);
    private Server server;

    @EventListener(ApplicationReadyEvent.class)
    public void start() throws IOException {
        int port = 7070;
        server = NettyServerBuilder.forPort(port)
                .addService(new GreeterService())
                .build()
                .start();
        logger.info("gRPC server started on port {}", port);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            logger.info("Shutting down gRPC server...");
            stop();
        }));
    }

    public void stop() {
        if (server != null) {
            server.shutdown();
            logger.info("gRPC server stopped");
        }
    }
}
