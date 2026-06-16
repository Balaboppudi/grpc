package com.test;

import io.grpc.stub.StreamObserver;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class ResponseObserver<T> implements StreamObserver<T> {
    List<T> observer =new ArrayList<>();
    CountDownLatch countDownLatch;

    @Override
    public void onNext(T t) {

    }

    @Override
    public void onError(Throwable throwable) {

    }

    @Override
    public void onCompleted() {

    }
}
