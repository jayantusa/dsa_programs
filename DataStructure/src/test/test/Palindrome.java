package test.test;

public class Palindrome {
    public static void main(String[] args) {
        System.out.println(isChk("madam"));
    }

    public static boolean isChk(String word) {

        char[] chars = word.toCharArray();
        int start = 0;
        int end = chars.length - 1;
        while (start < end) {
            if (chars[start] != chars[end]) {
                return false;
            } else {
                start++;
                end--;
            }
        }
        return true;
    }

    public static boolean isPalindrome(String word) {
        char[] chars = word.toCharArray();
        int start = 0;
        int end = word.length() - 1;
        while (start < end) {
            if (chars[start] != chars[end]) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
