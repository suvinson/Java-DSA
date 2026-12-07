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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ls = new ArrayList<>();
        int level = 0;
        return check(root ,level ,  ls);
    }
    private List<Integer> check(TreeNode root ,int level ,  List<Integer> ls)
    {
        if(root == null)
        {
            return ls;
        }
        if(ls.size() == level)
        {
            ls.add(root.val);
        }
        check(root.right , level + 1 , ls);
        check(root.left , level + 1 , ls);
        return ls;
    }
}
public class BT_right_view {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(4);

        Solution sol = new Solution();

        List<Integer> result = sol.rightSideView(root);

        System.out.println(result);
    }
}
