package com.test;

import com.demo.banking.BankingServiceGrpc;
import com.demo.banking.TransferServiceGrpc;
import org.example.server.GrpcServerV2;
import org.example.servicce.BankServiceImpl;
import org.example.servicce.TransferServiceImpl;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

public abstract class AbstractAsyncTest extends AbstractChannelTest{
    private final GrpcServerV2 server = GrpcServerV2.createServer(6565,new BankServiceImpl(),new TransferServiceImpl());
    BankingServiceGrpc.BankingServiceStub bankingServiceStub;
    TransferServiceGrpc.TransferServiceStub transferServiceStub;
    @BeforeAll
    public void startServer(){

        server.startServer();
        bankingServiceStub=BankingServiceGrpc.newStub(managedChannel);
        transferServiceStub = TransferServiceGrpc.newStub(managedChannel);
    }
    @AfterAll
    public void stopServer(){
        server.stop();
    }
}
