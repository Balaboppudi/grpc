package com.test;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class AbstractChannelTest {
protected ManagedChannel managedChannel;

@BeforeAll
public void setManagedChannel(){
    managedChannel = ManagedChannelBuilder.forAddress("localhost",6565).
            usePlaintext().build();
}
@AfterAll
public void stopChannel() throws InterruptedException {
this.managedChannel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
}


}
