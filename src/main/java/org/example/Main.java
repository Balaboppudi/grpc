package org.example;

import com.test.mypack.Mypack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      Mypack.Employee employee= Mypack.Employee.newBuilder().setEno("E123")
                . setAge(1).setSalary(123).build();
        System.out.println(employee);
    }
}