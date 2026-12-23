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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
       int subTree = checkSubTree(root,subRoot);
       if(subTree==0){
        return true;
       }
       return false;
    }

    public int checkSubTree(TreeNode root, TreeNode subRoot){
        if(root==null){
            return -1;
        }
        int currentMatch = checkSameTree(root, subRoot);

         if (currentMatch == 0) {
            return 0;
        }

        int leftRootNode = checkSubTree(root.left,subRoot);
        if(leftRootNode==0){
            return 0;
        }
        int rightRootNode = checkSubTree(root.right,subRoot);
        if(rightRootNode==0){
            return 0;
        }
        return -1;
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
