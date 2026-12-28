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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if(root==null){
            return list;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int queueSize = queue.size();
            for(int i=0; i<queueSize; i++){
             TreeNode removed = queue.poll();
                if(i==queueSize-1){
                    list.add(removed.val);
                }
                if(removed.left!=null){
                    queue.offer(removed.left);
                }
                if(removed.right!=null){
                    queue.offer(removed.right);
                }
            }
        }
        return list;
    }
}
