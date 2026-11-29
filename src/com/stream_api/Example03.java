package com.stream_api;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Example03 {
    public static void main(String[] args) {
        AbstractList<String> al = new ArrayList<String>();
        al.add("Mohan Gawande");
        al.add("Jivan Patil");
        al.add("Ajay Deshmukh");
        al.add("Ansh Shivnekar");
        al.add("Sopan Kitukle");
        al.add("Shivaji Maharaj");
        al.add("Maharana Pratap");
        al.add("APJ Abdul Kalam");
        al.add("Ram Vyawhare");
        al.add("Sham Chavhan");

        System.out.println(al); //inserting order
        List<String> list = al.stream().sorted((i1, i2)->i1.compareTo(i2)).collect(Collectors.toList());
        System.out.println(list);

        Comparator<String> c =
                (s1,s2)->{
                        int l1 = s1.length();
                        int l2 = s2.length();
                        if(l1<l2) return +1;
                        else if(l1>l2) return -1;
                        else return s1.compareTo(s2);
                };
        List<String> sortedBasedLength  = al.stream().sorted(c).collect(Collectors.toList());
        System.out.println(sortedBasedLength);

    }
}
