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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0 ; i < inorder.length ; i++)
        {
            map.put(inorder[i] , i);
        }

        TreeNode root = buildTree(preorder , 0 , preorder.length - 1 , inorder , 0 , inorder.length - 1 , map);
        return root;
    }
    private TreeNode buildTree(int[] preorder , int preStart , int preEnd , int[] inorder , int inStart , int inEnd , Map<Integer , Integer> map)
    {
        if(preStart > preEnd || inStart > inEnd)
        {
            return null;
        }

        TreeNode root = new TreeNode(preorder[preStart]);
        int inRoot = map.get(root.val);
        int numLeft = inRoot - inStart;
        root.left = buildTree(preorder , preStart + 1 , preStart + numLeft , inorder , inStart , inRoot - 1 , map );
        root.right = buildTree(preorder , preStart + numLeft + 1 , preEnd , inorder , inRoot + 1 , inEnd , map);
        return root;
    }
}
public class BT_from_Inorder_Preorder {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the preorder array size : ");
        int n1 = scn.nextInt();
        System.out.println("Enter the preorder array elements : ");
        int[] pre = new int[n1];
        for(int i = 0 ; i < n1 ; i++)
        {
            pre[i] = scn.nextInt();
        }
        System.out.println("Enter the inorder array size : ");
        int n2 = scn.nextInt();
        System.out.println("Enter the inorder array elements : ");
        int[] in = new int[n2];
        for(int i = 0 ; i < n2 ; i++)
        {
            in[i] = scn.nextInt();
        }
        Solution sol = new Solution();
        TreeNode root = sol.buildTree(pre, in);
        BT_from_Inorder_Preorder obj = new BT_from_Inorder_Preorder();
        System.out.println("Preorder");
        obj.preOrder(root);
        System.out.println("\nPreorder");
        obj.inOrder(root);
        System.out.println("\nPreorder");
        obj.postOrder(root);
    }
    public void preOrder(TreeNode root)
    {
        if(root == null)
        {
            return;
        }
        System.out.print(root.val + " ");
        preOrder(root.left);
        preOrder(root.right);
    }
     public void inOrder(TreeNode root)
    {
        if(root == null)
        {
            return;
        }
        inOrder(root.left);
        System.out.print(root.val + " ");
        inOrder(root.right);
    }
     public void postOrder(TreeNode root)
    {
        if(root == null)
        {
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val + " ");
    }
}
