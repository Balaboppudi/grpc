package com.test;

import com.demo.banking.BankingServiceGrpc;
import org.example.server.GrpcServer;
import org.example.server.GrpcServerV2;
import org.example.servicce.BankServiceImpl;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

public abstract class AbstractTest extends AbstractChannelTest{
    private final GrpcServerV2 server = GrpcServerV2.createServer(6565,new BankServiceImpl());
    BankingServiceGrpc.BankingServiceBlockingStub bankingServiceStub;
    @BeforeAll
    public void startServer(){
        server.startServer();
        bankingServiceStub=BankingServiceGrpc.newBlockingStub(managedChannel);
    }
    @AfterAll
    public void stopServer(){
        server.stop();
    }
}
