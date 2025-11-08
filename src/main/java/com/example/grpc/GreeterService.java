package com.example.grpc;

import com.example.grpc.proto.GreeterGrpc;
import com.example.grpc.proto.HelloReply;
import com.example.grpc.proto.HelloRequest;
import io.grpc.stub.StreamObserver;

class GreeterService extends GreeterGrpc.GreeterImplBase {

    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {

        String name = request.getName().isBlank() ? "世界" : request.getName();
        HelloReply reply = HelloReply.newBuilder()
                .setMessage("你好, " + name + "!")
                .build();
        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }
}

