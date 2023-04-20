package com.guzi.sherly.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/**
 * @author fudonghui
 * @version 1.0
 * @date 2023/4/13 0:13
 */
public class StreamSortB {
    public static void main(String[] args) {
        ArrayList<Integer> integers = new ArrayList<>();
        boolean b = integers.addAll(Arrays.asList(new Integer[]{5,4,3,2,1}));
        integers.stream().sorted(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return 0;
            }
        });
    }
}
