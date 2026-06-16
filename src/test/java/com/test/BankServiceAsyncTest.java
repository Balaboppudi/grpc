package com.test;


import com.demo.banking.BankRequest;
import com.demo.banking.BankResponse;
import io.grpc.stub.StreamObserver;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CountDownLatch;

public class BankServiceAsyncTest extends AbstractAsyncTest{

    Logger logger= LoggerFactory.getLogger(BankServiceAsyncTest.class.getName());

@Test
    public void bankAccountTest(){
    var bankingRequest = BankRequest.newBuilder().setAccountNo(2).build();
    var latch=new CountDownLatch(1);
    bankingServiceStub.getBalance(bankingRequest, new StreamObserver<BankResponse>() {
        @Override
        public void onNext(BankResponse bankResponse) {
            Assertions.assertEquals(100, bankResponse.getAccountBalance());
            latch.countDown();
        }

        @Override
        public void onError(Throwable throwable) {

        }

        @Override
        public void onCompleted() {

        }
    });
    try {
        latch.await();
    } catch (InterruptedException e) {
        throw new RuntimeException(e);
    }
//    Assertions.assertEquals(100,balance.getAccountBalance());
}
}
