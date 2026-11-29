package com.stream_api;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Example04 {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<Integer>();
//        al.add(10);
//        al.add(5);
//        al.add(7);
//        al.add(2);
//        al.add(9);
//        al.add(6);
//        al.removeAll(al);
        System.out.println(al);

        List<Integer> l= al.stream().sorted().collect(Collectors.toList());
        System.out.println(l);

//        get method is optional class method
        Optional opt = al.stream().min((i1, i2)->i1.compareTo(i2));
        if(opt.isPresent()){
            System.out.println(opt.get());
        }else{
            System.out.println("obj is not found");
        }
        System.out.println(opt);

        al.add(10);
        al.add(5);
        al.add(7);
        al.add(2);
        al.add(9);
        al.add(6);

        System.out.println(al);

        Integer min = al.stream().min((i1,i2)->i1.compareTo(i2)).get();
        System.out.println("Min value: "+min);

        Integer max = al.stream().max((i1,i2)->i1.compareTo(i2)).get();
        System.out.println("Max value: "+max);

//        if we want to get the element one by one form collection then use the forEach() method
        al.stream().forEach(System.out::println);

    }
}
