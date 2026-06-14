package com.example;
import com.demo.grps.Food;
import com.demo.grps.Names;
import com.demo.grps.Person;
import com.demo.grps.PersonOuterClass;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<Names> otherNames = List.of(Names.newBuilder().setName("Trump").build(),Names.newBuilder().setName("Biden").build());
        Map<Integer, Food> foodByDay=new HashMap<>();
        foodByDay.put(1,Food.newBuilder().setName("Chicken").build());
        foodByDay.put(2,Food.newBuilder().setName("Rice").build());
        Person person=      Person.newBuilder().setAge(40).setName("Test1").addAllNames(otherNames)
                        .putAllFoodByDay(foodByDay).

                build();
        System.out.println(person);
    }
}