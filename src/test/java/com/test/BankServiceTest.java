package com.test;


import com.demo.banking.BankRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BankServiceTest extends AbstractTest{

    Logger logger= LoggerFactory.getLogger(BankServiceTest.class.getName());

@Test
    public void bankAccountTest(){
    var bankingRequest = BankRequest.newBuilder().setAccountNo(2).build();
    var balance= bankingServiceStub.getBalance(bankingRequest);
//    Assertions.assertEquals(100,balance.getAccountBalance());
}
}
