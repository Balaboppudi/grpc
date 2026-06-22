package org.example.servicce;

import com.demo.banking.TransferRequest;
import com.demo.banking.TransferResponse;
import com.demo.banking.TransferServiceGrpc;
import io.grpc.stub.StreamObserver;

public class TransferServiceImpl extends TransferServiceGrpc.TransferServiceImplBase {
    @Override
    public StreamObserver<TransferRequest> transfer(StreamObserver<TransferResponse> responseObserver) {
        return new TransferRequestStreamObserver(responseObserver);
    }
}
