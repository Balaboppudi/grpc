package org.example;

import com.demo.banking.BankRequest;
import com.demo.banking.BankResponse;
import com.demo.banking.BankingServiceGrpc;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.CallStreamObserver;
import io.grpc.stub.StreamObserver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AsyncClient {
   static Logger logger = LoggerFactory.getLogger(AsyncClient.class.getName());
    public static void main(String[] args) {
        var chanel=ManagedChannelBuilder.forAddress("localhost",6565).
                usePlaintext().build();
        var stub = BankingServiceGrpc.newStub(chanel);
       stub.getBalance(BankRequest.newBuilder().setAccountNo(1).build(),
               new StreamObserver<BankResponse>() {
                   @Override
                   public void onNext(BankResponse bankResponse) {
                       logger.info("Balance is ---------{}" ,bankResponse.getAccountBalance());
                   }

                   @Override
                   public void onError(Throwable throwable) {

                   }

                   @Override
                   public void onCompleted() {
                        logger.info("Request completed!!!!");
                   }
               }
       );

        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
