package org.example.servicce;

import com.demo.banking.AllAccounts;
import com.demo.banking.BankRequest;
import com.demo.banking.BankResponse;
import com.demo.banking.BankingServiceGrpc;
import com.google.protobuf.Empty;
import io.grpc.stub.StreamObserver;
import org.example.repository.AccountRepository;

import java.util.List;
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
}
