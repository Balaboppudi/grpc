package org.example.servicce;

import com.demo.banking.*;
import com.google.protobuf.Empty;
import io.grpc.stub.StreamObserver;
import org.example.repository.AccountRepository;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class BankServiceImpl extends BankingServiceGrpc.BankingServiceImplBase {
    @Override
    public void getBalance(BankRequest request, StreamObserver<BankResponse> responseObserver) {

        var accountNo = request.getAccountNo();
        var balance = AccountRepository.getBalance(accountNo);
        responseObserver.onNext(BankResponse.newBuilder().
                setAccountNo(accountNo).setAccountBalance(balance).build());

        responseObserver.onCompleted();


    }

    @Override
    public void getAllAccounts(Empty request, StreamObserver<AllAccounts> responseObserver) {
       List<BankResponse> allAccounts= AccountRepository.getAllAccounts().entrySet().stream()
                .map(e->BankResponse.newBuilder().setAccountNo(e.getKey()).setAccountBalance(e.getValue()).build()).toList();

       responseObserver.onNext(AllAccounts.newBuilder().addAllBankResponses(allAccounts).build());
       responseObserver.onCompleted();
    }

    @Override
    public void withDrawMoney(WithDrawRequest request, StreamObserver<Money> responseObserver) {
       var accountNumber = request.getAccountNo();
       var amountToWithDraw = request.getAmount();
        for (int i = 0; i < amountToWithDraw/10; i++) {
            AccountRepository.withDrawAmount(accountNumber,10);
            responseObserver.onNext(Money.newBuilder().setAmountDrawn(amountToWithDraw).setBalance(AccountRepository.getBalance(accountNumber)).build());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        responseObserver.onCompleted();


    }

    @Override
    public StreamObserver<DepositRequest> depositAmount(StreamObserver<BankResponse> responseObserver) {
        return new DepositRequestStreamObserver(responseObserver);
    }
}
