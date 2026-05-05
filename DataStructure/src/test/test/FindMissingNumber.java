package test.test;

public class FindMissingNumber {
    public static void main(String[] args) {
        int[] array = {1,3,4,5,6};
        System.out.println(findMissing(array));
    }

    public static int findMissing(int[] array) {
        int n = array.length + 1;
        int sum = n * (n + 1) / 2;
        for (int num : array) {
            sum = sum - num;
        }
        return sum;
    }
}
