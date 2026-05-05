package com.linkedlist.singly.dsa_patterns;

import java.util.Stack;

public class CelebrityProblem {
    public static void main(String[] args) {
        int[][] arr = {
                {0, 1, 0},
                {0, 0, 0},
                {0, 1, 0}};
        System.out.println(getCel(arr));
    }

    public static int getCel(int[][] array) {

        int n = array.length;
        Stack<Integer> stack = new Stack<>();

        // Step 1: Push all candidates
        for (int i = 0; i < n; i++) {
            stack.push(i);
        }

        // Step 2: Find potential celebrity
        while (stack.size() > 1) {
            int i = stack.pop();
            int j = stack.pop();

            if (array[i][j] == 0) {
                stack.push(i); // i may be celebrity
            } else {
                stack.push(j); // j may be celebrity
            }
        }

        int celebrity = stack.pop();

        // Step 3: Verify celebrity
        for (int i = 0; i < n; i++) {
            if (i != celebrity) {
                // Celebrity should not know anyone
                // Everyone should know celebrity
                if (array[celebrity][i] == 1 || array[i][celebrity] == 0) {
                    return -1;
                }
            }
        }

        return celebrity;
    }


    /*public static int getCelebrity(int[][] array) {

        int n = array.length;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            stack.push(i);
        }

        while (stack.size() > 1) {

            int i = stack.pop();
            int j = stack.pop();

            if (array[i][j] == 0) {
                stack.push(i);
            } else {
                stack.push(j);
            }
        }
        int celebrity = stack.pop();

        for (int i = 0; i < n; i++) {
            if ((i != celebrity) && (array[i][celebrity] == 0 || array[celebrity][i] == 1)) {
                return -1;
            } else {
                return celebrity;
            }
        }
        return -1;
    }*/


}
