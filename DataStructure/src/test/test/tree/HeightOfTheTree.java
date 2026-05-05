package test.test.tree;

import java.util.LinkedList;
import java.util.Queue;

public class HeightOfTheTree {
    private static TreeNode root;

    private class TreeNode {
        private int data;
        private TreeNode left;
        private TreeNode right;

        public TreeNode(int data) {
            this.data = data;
        }
    }

    public void createTree() {
        TreeNode one = new TreeNode(1);
        TreeNode two = new TreeNode(2);
        TreeNode three = new TreeNode(3);
        TreeNode four = new TreeNode(3);

        root = three;
        three.left = one;
        three.right = two;
        two.right = four;
    }

    public static int height(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int numberOfLevels = -1;

        while (true) {
            int nodeCountAtLevel = queue.size();

            if (nodeCountAtLevel == 0) {
                return numberOfLevels;
            }

            while (nodeCountAtLevel > 0) {
                TreeNode temp = queue.poll();
                if (temp.left != null) {
                    queue.offer(temp.left);
                }
                if (temp.right != null) {
                    queue.offer(temp.right);
                }
                nodeCountAtLevel--;
            }
            numberOfLevels++;
        }
    }

    public static void main(String[] args) {
        HeightOfTheTree tree = new HeightOfTheTree();
        tree.createTree();
        System.out.println(height(root));
    }
}
