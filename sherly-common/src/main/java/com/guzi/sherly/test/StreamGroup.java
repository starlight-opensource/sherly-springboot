package com.guzi.sherly.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

/**
 * @author fudonghui
 * @version 1.0
 * @date 2023/4/13 0:13
 */
public class StreamGroup {
    public static void main(String[] args) {
        ArrayList<Integer> integers = new ArrayList<>();
        boolean b = integers.addAll(Arrays.asList(new Integer[]{1, 2, 3, 4, 5}));
        integers.stream().sorted(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return 0;
            }
        }).collect(Collectors.groupingBy(o -> o));
    }
}
