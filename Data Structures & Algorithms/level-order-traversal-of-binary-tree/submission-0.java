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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root==null){
            return result;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
             int queueSize = queue.size();
             List<Integer> list = new ArrayList<>();
             for(int i=0; i<queueSize; i++){
                TreeNode removed = queue.poll();
                list.add(removed.val);
                if(removed.left!=null){
                    queue.offer(removed.left);
                }
                if(removed.right!=null){
                    queue.offer(removed.right);
                }
            }
            result.add(list);
        }
        return result;
    }
}
