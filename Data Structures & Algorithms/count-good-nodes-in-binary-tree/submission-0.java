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
    public int currMax = Integer.MIN_VALUE;
    public int goodNodes(TreeNode root) {
        return goodNodes(root,currMax); 
    }

    public int goodNodes(TreeNode node, int currMax){
        if(node==null){
            return 0;
        }
        int currentNodeCount = 0;
        if(node.val>=currMax){
            currentNodeCount=1;
        }
        currMax = Math.max(currMax,node.val);
        int leftSideCount = goodNodes(node.left,currMax);
        int rightSideCount = goodNodes(node.right,currMax);
        return currentNodeCount+leftSideCount+rightSideCount;
    }

}
