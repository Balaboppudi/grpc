package com.test;


import com.demo.banking.BankRequest;
import com.demo.banking.BankResponse;
import com.demo.banking.DepositRequest;
import com.demo.banking.Money;
import io.grpc.stub.StreamObserver;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CountDownLatch;
import java.util.stream.IntStream;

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
@Test
    public void testDeposit(){
    var responseObserver=ResponseObserver.<BankResponse>create();
    var clientObserver = bankingServiceStub.depositAmount(responseObserver);
    clientObserver.onNext(DepositRequest.newBuilder().setAccountNo(1).build());
    IntStream.rangeClosed(1,10).mapToObj(i-> DepositRequest.newBuilder().setMoney(Money.newBuilder().setBalance(100).build()).build())
            .forEach(clientObserver::onNext);
    clientObserver.onCompleted();
    responseObserver.await();

    Assertions.assertEquals(1, responseObserver.getItems().size());
    Assertions.assertEquals(1100, responseObserver.getItems().stream().findFirst().get().getAccountBalance());
    Assertions.assertNull(responseObserver.getThrowable());
}

}
