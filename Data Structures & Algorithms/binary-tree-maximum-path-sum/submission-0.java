/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    int maxSum= Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        findMaxPathSum(root);
        return maxSum;
    }

    public int findMaxPathSum(TreeNode node) {

        if(node==null){
            return 0;
        }
        int leftGain = Math.max(0,findMaxPathSum(node.left));
        int rightGain = Math.max(0,findMaxPathSum(node.right));

        int completePath = leftGain+node.val+rightGain;
        maxSum = Math.max(maxSum,completePath);

        return node.val + Math.max(leftGain,rightGain);
    }
}
