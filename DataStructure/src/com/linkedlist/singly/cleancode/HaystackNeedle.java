package com.linkedlist.singly.cleancode;

public class HaystackNeedle {
    public static void main(String[] args) {
        HaystackNeedle haystackNeedle=new HaystackNeedle();
        int a=haystackNeedle.strStr("jayantyantyant","yant");
        System.out.println(a);
    }

    public int strStr(String haystack, String needle) {
        for (int i = 0; ; i++) {
            for (int j = 0; ; j++) {
                if (j == needle.length())
                    return i;
                if (i + j == haystack.length())
                    return -1;
                if (needle.charAt(j) != haystack.charAt(i + j))
                    break;
            }
        }
    }
}
