import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Test {

    public static void main(String[] args) {
        int[] array = {1, 4, 9, 5, 1, 7, 3, 12};
        System.out.println(Arrays.toString(twoSumHashMap(array, 15)));
        //System.out.println(Arrays.toString(twoSumBefore(array, 5)));
        //twoSumAfter(array, 5);
        //int[] array = {1, 1, 0, 0, 1, 0, 1, 0, 0};
        //System.out.println(Arrays.toString(moveZeros(array)));
    }

    public static int[] twoSumBefore(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 1; j < array.length; j++) {
                if (array[i] + array[j] == target) {
                    if (i != j) {
                        return new int[]{i, j};
                    }
                }
            }
        }
        return null;
    }

    public static void twoSumAfter(int[] array, int target) {
        int start = 0;
        int end = array.length - 1;
        while (start < end) {
            int currentSum = array[start] + array[end];
            if (currentSum == target) {
                System.out.println(start + " " + end);
            }
            if (currentSum < target) {
                start++;
            } else {
                end--;
            }
        }
    }

    public static int[] twoSumHashMap(int[] array, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < array.length; i++) {
            int x = array[i];
            int y = target - x;
            if (map.containsKey(y)) {
                return new int[]{map.get(y), i};
            }
            map.put(x, i);
        }
        return new int[]{-1, -1};
    }

    public static int[] moveZeros(int[] array) {
        int left = 0;//Pointer for placing non-zeros element
        //Iterate with right pointer
        for (int right = 0; right <= array.length - 1; right++) {
            if (array[right] != 0) {
                //Swap elements if right pointer finds a non-zero
                int temp = array[left];
                array[left] = array[right];
                array[right] = temp;
                left++; //move left pointer forward
            } //Time Complexity = O(n)   Space Complexity O(n)
        }
        return array;
    }

    public static int[] twoSum(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int x = arr[i];
            if (map.containsKey(target - x))
                return new int[]{map.get(target - x) + 1, i + 1};
            map.put(x, i);
        }
        throw new IllegalArgumentException("No Two Sum");
    }

    public static int[] twoSum2(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[]{arr[i], arr[j]};
                }
            }
        }
        throw new IllegalArgumentException("Not Two Sum");
    }


    public static int reverseNo1(int x) {
        int rem = 0;
        int sum = 0;
        while (x > 0) {
            rem = x % 10;
            sum = sum * 10 + rem;
            x = x / 10;
        }
        return sum;
    }

    public static int reverseNo2(int x) {
        int rem = 0;
        while (x != 0) {
            if (Math.abs(rem) > 214748364)
                return 0;
            rem = rem * 10 + x % 10;
            x = x / 10;
        }
        return rem;
    }

    public static boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {

            while (i < j && Character.isLetterOrDigit(s.charAt(i)))
                i++;
            while (i < j && Character.isLetterOrDigit(s.charAt(j)))
                j--;
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j)))
                return false;
            i++;
            j--;
        }
        return true;
    }


}
