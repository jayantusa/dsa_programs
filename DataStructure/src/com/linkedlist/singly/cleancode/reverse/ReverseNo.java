package com.linkedlist.singly.cleancode.reverse;

public class ReverseNo {

    public static void main(String[] args) {
        System.out.println(rev1(123));
    }

    public static int rev1(int x) {
        int ret = 0;
        while (x != 0) {
            if (Math.abs(ret) > 214748364) {
                return 0;
            }
            ret = ret * 10 + x % 10;
            x = x / 10;
        }
        return ret;
    }

    public static int rev(int x) {
        int ret = 0;
        while (x != 0) {
            ret = ret * 10 + x % 10;
            x = x / 10;
        }
        return ret;
    }

    public static int reverse(int x) {
        int ret = 0;
        while (x != 0) {
            ret = ret * 10 + x % 10;
            x = x / 10;
        }
        return ret;
    }
}
