package dev.uday.grpc_demo.service;

import dev.uday.grpc_demo.proto.GreeterGrpc;
import dev.uday.grpc_demo.proto.HelloReply;
import dev.uday.grpc_demo.proto.HelloRequest;
import dev.uday.grpc_demo.proto.NestedMessage;
import io.grpc.stub.StreamObserver;

import java.util.List;

public class GreeterService extends GreeterGrpc.GreeterImplBase {

    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
        String name = request.getName();
        HelloReply reply = HelloReply.newBuilder()
                .setMessage("Hello, " + (name.isEmpty() ? "world" : name))
                .setRandomNumber(42)
                .setNested(NestedMessage.newBuilder()
                        .setId(1)
                        .setInfo("Sample nested message")
                        .build())
                .addAllArray(List.of("item1", "item2", "item3"))
                .build();
        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }
}

