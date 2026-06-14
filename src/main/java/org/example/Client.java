package org.example;

import com.demo.banking.BankRequest;
import com.demo.banking.BankingServiceGrpc;
import io.grpc.ManagedChannelBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Client {
   static Logger logger = LoggerFactory.getLogger(Client.class.getName());
    public static void main(String[] args) {
        var chanel=ManagedChannelBuilder.forAddress("localhost",6565).
                usePlaintext().build();
        var stub = BankingServiceGrpc.newBlockingStub(chanel);
       var balance= stub.getBalance(BankRequest.newBuilder().setAccountNo(1).build());
       logger.info("Balance is-----{}",balance.getAccountBalance());
    }
}
