package com.stream_api;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class Example05 {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<Integer>();
        al.add(10);
        al.add(5);
        al.add(4);
        al.add(4);
        al.add(2);

        System.out.println(al);
        Consumer<Integer> c = i->{
            System.out.println("The square of "+i+" is: "+(i*i));
        };
        al.stream().forEach(c);
        Stream.of(c).forEach(System.out::println);
    }
}
