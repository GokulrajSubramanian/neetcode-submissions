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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        int isSame = checkSameTree(p,q);
        if(isSame==-1){
            return false;
        }
        return true;
    }
    public int checkSameTree(TreeNode p, TreeNode q){

        if(p==null && q==null){
           return 0;
        }else if(p!=null && q!=null){
            if(p.val==q.val){
                int leftMatch = checkSameTree(p.left,q.left);
                if(leftMatch==-1){
                return-1;
                }   
                int rightMatch = checkSameTree(p.right,q.right);
                if(rightMatch==-1){
                    return-1;
                }   
            }else{
                return -1;
            }
        }
        else{
            return -1;
        }
        return 0;
    }
}
