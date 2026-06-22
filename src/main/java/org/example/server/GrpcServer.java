package org.example.server;

import io.grpc.ServerBuilder;
import org.example.servicce.BankServiceImpl;
import org.example.servicce.TransferServiceImpl;

public class GrpcServer {
    public static void main(String[] args) throws Exception {
//        var server = ServerBuilder.forPort(6565).addService(new BankServiceImpl()).build();
//       server.start();
//        server.awaitTermination();
    GrpcServerV2.createServer(6565, new BankServiceImpl(),new TransferServiceImpl())
            .startServer().await();

    }
}
