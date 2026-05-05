package test.test;

public class FindMinValueFromArray {
    public static void main(String[] args) {

        int[] array = {5, 3, 8, 9, 1, 2, 3};
        System.out.println(minValue(array));
    }

    public static int minValue(int[] array) {
        int min = array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }
}
