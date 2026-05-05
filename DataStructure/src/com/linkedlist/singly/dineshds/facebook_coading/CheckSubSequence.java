package com.linkedlist.singly.dineshds.facebook_coading;

public class CheckSubSequence {
    public static void main(String[] args) {
        System.out.println(isSubSeq("jayant", "jsa"));
    }

    private static boolean isSubSeq(String str, String seq) {
        if (str == null || str.isEmpty() || seq == null || seq.isEmpty()) {
            throw new IllegalArgumentException("Enter input");
        }
        int i = 0;
        int j = 0;
        while (i < str.length() && j < seq.length()) {
            if (str.charAt(i) == seq.charAt(j)) {
                j++;
            }
            i++;
        }
        return j == seq.length();
    }


}
