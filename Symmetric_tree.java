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
    public boolean isSymmetric(TreeNode root) {
        /* List<TreeNode> right = new ArrayList<>();
        List<TreeNode> left = new ArrayList<>();
        check_1(root , left);
        check_2(root, right);
        if(right.size() != left.size())
        {
            return false;
        }
        for(int i=0 ; i < left.size(); i++)
        {
            if(right.get(i) == null && left.get(i) == null)
            {
                continue;
            }
            if((right.get(i) == null && left.get(i) != null) || (right.get(i) != null && left.get(i) == null))
            {
                return false;
            }
            if(right.get(i).val != left.get(i).val)
            {
                return false;
            }
        }
        return true; */
        return root == null || check(root.right , root.left);
    }
    //optimised code 
    private boolean check(TreeNode right , TreeNode left)
    {
        if(right == null || left == null)
        {
            return right == left;
        }

        if(right.val != left.val)
        {
            return false;
        }
        return check(right.right , left.left) && check(right.left , left.right);
    }
   /*  //preorder 
    private TreeNode check_1(TreeNode root , List<TreeNode> left)
    {
        if(root == null)
        {
            left.add(null);
            return root;
        }
        left.add(root);
        left.add(check_1(root.left , left));
        left.add(check_1(root.right , left));
        return root;
    }
    //mirror preorder
    private TreeNode check_2(TreeNode root , List<TreeNode> right)
    {
        if(root == null)
        {
            right.add(null);
            return root;
        }
        right.add(root);
        right.add(check_2(root.right , right));
        right.add(check_2(root.left , right));
        return root;
    } */
}
public class Symmetric_tree {
    
public static TreeNode buildTree(Scanner scn) {
    System.out.println("Enter root value (-1 for null):");
    int val = scn.nextInt();

    if (val == -1) {
        return null;
    }

    TreeNode root = new TreeNode(val);
    Queue<TreeNode> queue = new LinkedList<>();
    queue.offer(root);

    while (!queue.isEmpty()) {
        TreeNode current = queue.poll();

        System.out.println("Enter left child of " + current.val + " (-1 for null):");
        int left = scn.nextInt();

        if (left != -1) {
            current.left = new TreeNode(left);
            queue.offer(current.left);
        }

        System.out.println("Enter right child of " + current.val + " (-1 for null):");
        int right = scn.nextInt();

        if (right != -1) {
            current.right = new TreeNode(right);
            queue.offer(current.right);
        }
    }

    return root;
}

    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        TreeNode root = buildTree(scn);

        Solution sol = new Solution();

        boolean result = sol.isSymmetric(root);

        if (result) 
        {
            System.out.println("The tree is symmetric.");
        }
        else
        {
            System.out.println("The tree is not symmetric.");
        }
    }
}
