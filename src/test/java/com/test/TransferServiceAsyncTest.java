package com.test;


import com.demo.banking.*;
import io.grpc.stub.StreamObserver;
import org.example.servicce.TransferRequestStreamObserver;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.stream.IntStream;

public class TransferServiceAsyncTest extends AbstractAsyncTest{

    Logger logger= LoggerFactory.getLogger(TransferServiceAsyncTest.class.getName());
    @Test
    public void test(){
        List<TransferRequest> transferRequests=
                List.of(TransferRequest.newBuilder().setFromAccount(1).setToAccount(1).setAmount(10).build(),
                TransferRequest.newBuilder().setFromAccount(1).setToAccount(1).setAmount(10).build(),
                TransferRequest.newBuilder().setFromAccount(1).setToAccount(2).setAmount(10).build(),
                TransferRequest.newBuilder().setFromAccount(2).setToAccount(1).setAmount(10).build()
                        );
        var responseObserver = ResponseObserver.<TransferResponse>create();
        var reqObserver = transferServiceStub.transfer(responseObserver);
        transferRequests.forEach(reqObserver::onNext);
        reqObserver.onCompleted();
        responseObserver.await();
        Assertions.assertEquals(4, responseObserver.getItems().size());
        Assertions.assertEquals(TransferStatus.REJECTED, responseObserver.getItems().get(0).getStatus());
        Assertions.assertEquals(TransferStatus.COMPLETED, responseObserver.getItems().get(3).getStatus());
        Assertions.assertEquals(TransferStatus.REJECTED, responseObserver.getItems().get(1).getStatus());
    }

}
