package org.example.servicce;

import com.demo.banking.BankRequest;
import com.demo.banking.BankResponse;
import com.demo.banking.BankingServiceGrpc;
import io.grpc.stub.StreamObserver;

public class BankServiceImpl extends BankingServiceGrpc.BankingServiceImplBase {
    @Override
    public void getBalance(BankRequest request, StreamObserver<BankResponse> responseObserver) {

        var accountNo = request.getAccountNo();
        var balance = accountNo*10;
        responseObserver.onNext(BankResponse.newBuilder().
                setAccountNo(accountNo).setAccountBalance(balance).build());

        responseObserver.onCompleted();


    }
}
