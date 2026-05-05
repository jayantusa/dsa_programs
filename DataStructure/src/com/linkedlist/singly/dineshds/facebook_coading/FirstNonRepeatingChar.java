package com.linkedlist.singly.dineshds.facebook_coading;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        System.out.println(nonRepeatCharFirst("jayant"));
    }

    private static char nonRepeatCharFirst(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("String is empty");
        }
        Map<Character, Integer> map = new HashMap();
        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < str.toCharArray().length; i++) {
            char ch = str.charAt(i);
            if (map.get(ch) == 1) {
                return ch;
            }
        }
        return 0;
    }
}
