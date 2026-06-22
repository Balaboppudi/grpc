package org.example.servicce;

import com.demo.banking.BankResponse;
import com.demo.banking.DepositRequest;
import io.grpc.stub.StreamObserver;
import org.example.repository.AccountRepository;

public class DepositRequestStreamObserver implements StreamObserver<DepositRequest> {

    private final StreamObserver<BankResponse> bankResponseStreamObserver;
    private Integer accNo;
    public DepositRequestStreamObserver(StreamObserver<BankResponse> bankResponseStreamObserver) {
        this.bankResponseStreamObserver = bankResponseStreamObserver;
    }

    @Override
    public void onNext(DepositRequest depositRequest) {
        switch (depositRequest.getRequestCase()){
            case ACCOUNT_NO ->this.accNo=depositRequest.getAccountNo();
            case MONEY -> AccountRepository.deposit(this.accNo, depositRequest.getMoney().getBalance());
        }
    }

    @Override
    public void onError(Throwable throwable) {

    }

    @Override
    public void onCompleted() {
        var responseObj = BankResponse.newBuilder().setAccountNo(this.accNo)
                .setAccountBalance(AccountRepository.getBalance(this.accNo)).build();
        bankResponseStreamObserver.onNext(responseObj);
        bankResponseStreamObserver.onCompleted();
    }
}
