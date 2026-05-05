package com.linkedlist.singly.dineshds.facebook_coading;

public class ReverseNumber {
    public static void main(String[] args) {
        System.out.println(reverseI("123"));
    }

    public static String reverseI(String number) {
        StringBuilder sb = new StringBuilder();
        /*for (char ch : number.toCharArray()) {
            sb.append(ch);
        }
        return sb.reverse().toString();*/
        char[] ch = number.toCharArray();
        for (int i = ch.length - 1; i >= 0; i--) {
            sb.append(ch[i]);
        }
        return sb.toString();
    }

    public static long reverseII(int number) {
        boolean isNegative = number < 0;
        if (isNegative) {
            number = number * -1;
        }
        int reverse = 0;
        int lastDigit;
        while (number > 0) {
            lastDigit = number % 10;
            reverse = reverse + 10 * lastDigit;
            number = number / 10;
        }
        return isNegative ? reverse * -1 : reverse;
    }


    public static long reverse(int number) {
        boolean isNegative = number < 0;
        if (isNegative) {
            number = number * -1;
        }
        long reverse = 0;
        int lastDigit;
        while (number > 0) {
            lastDigit = number % 10;
            reverse = reverse * 10 + lastDigit;
            number = number / 10;
        }
        return isNegative ? reverse * -1 : reverse;
    }
}
