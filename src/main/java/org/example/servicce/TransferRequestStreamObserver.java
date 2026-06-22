package org.example.servicce;

import com.demo.banking.BankResponse;
import com.demo.banking.TransferRequest;
import com.demo.banking.TransferResponse;
import com.demo.banking.TransferStatus;
import io.grpc.stub.StreamObserver;
import org.example.repository.AccountRepository;

public class TransferRequestStreamObserver implements StreamObserver<TransferRequest> {
    private final StreamObserver<TransferResponse> transferResponseStreamObserver;

    public TransferRequestStreamObserver(StreamObserver<TransferResponse> transferResponseStreamObserver) {
        this.transferResponseStreamObserver = transferResponseStreamObserver;
    }

    @Override
    public void onNext(TransferRequest transferRequest) {
        TransferStatus transferStatus=this.transfer(transferRequest);
        var transferResponse = this.buildTransferResponse(transferRequest,transferStatus);
        transferResponseStreamObserver.onNext(transferResponse);
    }

    @Override
    public void onError(Throwable throwable) {

    }

    @Override
    public void onCompleted() {

    }
    private TransferStatus transfer(TransferRequest transferRequest){
        var fromAccount= transferRequest.getFromAccount();
        var toAccount= transferRequest.getToAccount();
        var amount = transferRequest.getAmount();
        if(amount <= AccountRepository.getBalance(fromAccount) && fromAccount !=toAccount){
            AccountRepository.withDrawAmount(fromAccount,amount);
            AccountRepository.deposit(toAccount,amount);
        }else {
            return TransferStatus.REJECTED;
        }
        return TransferStatus.COMPLETED;
    }
    private TransferResponse buildTransferResponse(TransferRequest transferRequest, TransferStatus transferStatus){
       var fromAccount= BankResponse.newBuilder().setAccountNo(transferRequest.getFromAccount()).setAccountBalance(AccountRepository.getBalance(transferRequest.getFromAccount()));
       var toAccount= BankResponse.newBuilder().setAccountNo(transferRequest.getToAccount()).setAccountBalance(AccountRepository.getBalance(transferRequest.getToAccount()));
       return TransferResponse.newBuilder().setFromAccount(fromAccount).setToAccount(toAccount).setStatus(transferStatus).build();
    }

}
