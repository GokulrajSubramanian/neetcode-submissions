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
    public int preorderIndex = 0;
    HashMap<Integer, Integer> map = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // preorderIndex = 0;
        // map.clear();
        for(int i=0; i<inorder.length; i++){
            map.put(inorder[i],i);
        }
        TreeNode root = building(preorder,0,preorder.length-1);
        return root;
    }

    public TreeNode building(int[] preorder, int left, int right){
        if(left>right){
            return null;
        }
        int value = preorder[preorderIndex++];
        int mid = map.get(value);

        TreeNode node = new TreeNode(value);
        node.left = building(preorder, left, mid-1);
        node.right = building(preorder, mid+1, right);

        return node;
    }
}
