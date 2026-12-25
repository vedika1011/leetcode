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
 // 2
 //  3
 //   4
 //    5
 //     6
class Solution {
    public int minDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        int depth=0;
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int size=q.size();
            depth++;
            for(int i=0;i<size;i++){
                TreeNode node=q.poll();
                if(node.right==null && node.left==null){
                    return depth;
                }
                if(node.left!=null){
                q.add(node.left);}
                if(node.right!=null){
                    q.add(node.right);
                }
            }
        }
        return depth;

    }
}