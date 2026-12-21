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
    List<List<Integer>> rs=new ArrayList<>();
    // Set<List<Integer>> st=new HashSet<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
         if (root == null) {
        return rs; 
        }
        SumHelp(root,new ArrayList<>(),targetSum,0);
        //System.out.println(rs.size());
        
        return rs;
    }

    void SumHelp(TreeNode root,List<Integer> temp,int target,int sum){
        if(root ==null){
        //   
          return;  
        }
        temp.add(root.val);
        sum+=root.val;
        if(sum==target  && 
            root.left==null && root.right==null) rs.add(new ArrayList<>(temp));
        else{
        SumHelp(root.left,temp,target,sum);
        SumHelp(root.right,temp,target,sum);
        }
        temp.remove(temp.size()-1);
        
    }
}