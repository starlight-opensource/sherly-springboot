package com.guzi.sherly.test;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/**
 * @author fudonghui
 * @version 1.0
 * @date 2023/4/13 0:13
 */
public class BufferDemo {
    public static void main(String[] args) {
        byte[] bytes = {'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a'};
        ByteBuffer order = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN);
        System.out.println(order);
    }
}
