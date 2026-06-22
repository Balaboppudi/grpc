package org.example.repository;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AccountRepository {
  static   Map<Integer, Integer> ACCOUNTS_MAP = IntStream.range(1,10).boxed()
            .collect(Collectors.toMap(Function.identity(), v->100));

    public static Integer getBalance(Integer accNo){
       return ACCOUNTS_MAP.get(accNo);
    }

    public static void deposit(Integer accNo, Integer balance){
        ACCOUNTS_MAP.computeIfPresent(accNo, (k,v)->v+balance);
    }

    public static Map<Integer, Integer> getAllAccounts(){
        return ACCOUNTS_MAP;
    }
    public static void withDrawAmount(int accountNumber, int amount){
        ACCOUNTS_MAP.computeIfPresent(accountNumber,(k,v)->v-amount);

    }

}
