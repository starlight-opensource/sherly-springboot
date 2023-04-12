package com.guzi.sherly.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author fudonghui
 * @version 1.0
 * @date 2023/4/13 0:13
 */
public class StreamLimit {
    public static void main(String[] args) {
        ArrayList<Integer> integers = new ArrayList<>();
        boolean b = integers.addAll(Arrays.asList(new Integer[]{1, 2, 3, 4, 5}));
        integers.stream().skip(2).limit(3).forEach(System.out::println);
    }
}
