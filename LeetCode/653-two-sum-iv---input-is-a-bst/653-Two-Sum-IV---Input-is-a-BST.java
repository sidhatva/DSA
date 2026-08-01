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
    HashSet<Integer> set= new HashSet<>();
    boolean ans=false;
    void preOrder(TreeNode root,int k)
    {
        if( root == null)
        {
            return;
        }
        preOrder(root.left,k);
        int x= k-root.val;
        if(set.contains(x))
        {
        ans= true;
        return;
        }
       else{
        set.add(root.val);
       }
        preOrder(root.right,k);
       
    }
    public boolean findTarget (TreeNode root, int k) {
          preOrder(root,k);
          return ans;
    }
}