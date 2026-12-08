class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode(int x) { val = x; }
  }
 
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || p == root || q == root)
        {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left , p , q);
        TreeNode right = lowestCommonAncestor(root.right , p , q);

        if(left == null)
        {
            return right;
        }
        else if(right == null)
        {
            return left;
        }
        else
        {
            return root;
        }
    }
}
public class Least_common_Ancestor {
    public static void main(String arg[])
    {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);

        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        root.left.right.right = new TreeNode(4);
        root.left.right.left = new TreeNode(7);

        TreeNode p = root.left;
        TreeNode q = root.right;

        Solution sol = new Solution();
        TreeNode result = sol.lowestCommonAncestor(root, p, q);
        System.out.println("The LCA is : " + result.val);
    }
}
