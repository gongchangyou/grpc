package com.example.grpc;

import io.grpc.Grpc;
import io.grpc.InsecureServerCredentials;
import io.grpc.Server;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public final class GrpcServer {

    private static final int PORT = 50051;

    public static void main(String[] args) throws IOException, InterruptedException {
        GrpcServer server = new GrpcServer();
        server.start();
        server.blockUntilShutdown();
    }

    private Server server;

    private void start() throws IOException {
        server = Grpc.newServerBuilderForPort(PORT, InsecureServerCredentials.create())
                .addService(new GreeterService())
                .build()
                .start();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("关闭 gRPC 服务器，因为 JVM 正在退出...");
            try {
                GrpcServer.this.stop();
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
            System.out.println("服务器已关闭。");
        }));

        System.out.printf("服务器已在端口 %d 启动。%n", PORT);
    }

    private void stop() throws InterruptedException {
        if (server != null) {
            server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
        }
    }

    private void blockUntilShutdown() throws InterruptedException {
        if (server != null) {
            server.awaitTermination();
        }
    }
}

