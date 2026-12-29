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

    public int counter =0;
    public int kthSmallest(TreeNode root, int k) {
        int result = findKthElement(root,k);
        return result;
    }

    public int findKthElement(TreeNode node, int k){
        if(node==null){
            return -1;
        }
        int leftResult = findKthElement(node.left,k);
        if(leftResult!=-1){
            return leftResult;
        }
        counter++;
        
        if(counter==k){
            return node.val;
        }
        return findKthElement(node.right,k);
    }
}
