package com.stream_api;

import java.util.stream.Stream;

public class Example06 {
    public static void main(String[] args) {
        Stream<Integer> s = Stream.of(9,99,999,9999,99999,9999999);
        s.forEach(System.out::println);

        Integer[] arr = {10,20,30,40,50,60,70};
        Stream.of(arr).forEach(System.out::println);
    }
}
