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
    public boolean isCompleteTree(TreeNode root) {
     Queue<TreeNode> q = new LinkedList<>();
    //  ArrayList<TreeNode> temp=new ArrayList<>();
     q.offer(root);
     boolean check=false;
     while(!q.isEmpty())
     { 
       int length=q.size();
       for(int i=0;i<length;i++)
       {
         TreeNode cur=q.remove();
            if(cur==null)
        {
            check=true;
        }
          else{ 
         if(check)
         {
            return false;
         }
           q.offer(cur.left);
       q.offer(cur.right);
          }
     

       }  
     }
    
       return true;

    }
}