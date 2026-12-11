import java.util.*;
class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
  }
 
class Solution {
    public int countNodes(TreeNode root) {
        if(root == null)
        {
            return 0;
        }
        int lh = check_l(root);
        int rh = check_r(root);

        if(lh == rh)
        {
            int ans = 1;
            for(int i = 0 ; i < lh ; i++)
            {
                ans = ans * 2;
            }
            return ans - 1;
        }
        else
        {
            int left = countNodes(root.left);
            int right = countNodes(root.right);
            return left + right + 1;
        }
    }
    private int check_l(TreeNode root)
    {
        int count = 1;
        while(root.left != null)
        {
            count++;
            root = root.left;
        }
        return count;
    }
    private int check_r(TreeNode root)
    {
        int count = 1;
        while(root.right != null)
        {
            count++;
            root = root.right;
        }
        return count;
    }
}
public class Count_complete_tree_node {
    public static void main(String arg[])
    {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        Solution sol = new Solution();
        int ans = sol.countNodes(root);
        System.out.println("The complete tree nodes count is : " + ans);
    } 
}
