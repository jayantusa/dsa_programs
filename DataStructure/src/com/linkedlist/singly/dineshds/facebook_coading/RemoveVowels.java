package com.linkedlist.singly.dineshds.facebook_coading;

import java.util.*;

public class RemoveVowels {
    public static void main(String[] args) {
        System.out.println(remove("jayant"));
    }

    public static String remove(String str) {
        String vowel = "aeiou";
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("String is Empty...!");
        }
        Map map = new HashMap();
        for (char ch : vowel.toCharArray()) {
            map.put(ch, 0);
        }
        StringBuilder sb=new StringBuilder();
        for (char ch : str.toCharArray()) {
            if (!map.containsKey(ch)) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

   /* public static String removeVowel(String str) {
        Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');
        StringBuilder sb = new StringBuilder();
        for (char ch : str.toCharArray()) {
            if (!vowels.contains(ch)) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }*/

}
