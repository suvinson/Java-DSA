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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if(inorder == null || postorder == null || inorder.length != postorder.length )
            return null;
        Map<Integer , Integer> hs = new HashMap<>();
        for(int i = 0 ; i < inorder.length ; i++)
        {
            hs.put(inorder[i] , i);
        }

        return build(inorder , 0 , inorder.length - 1 , postorder , 0 , postorder.length - 1, hs);
    }
    private TreeNode build(int[] inorder , int is , int ie , int[] postorder , int ps , int pe , Map<Integer , Integer> hs)
    {
        if(is > ie || ps > pe)
            return null;
        TreeNode root = new TreeNode(postorder[pe]);
        int inRoot = hs.get(postorder[pe]);
        int numsLeft = inRoot - is;

        root.left = build(inorder , is , inRoot - 1 , postorder , ps , ps + numsLeft - 1 , hs );
        root.right = build(inorder , inRoot + 1 , ie , postorder , ps + numsLeft , pe - 1 , hs);
        return root;
    }
}
public class BT_from_Inorder_Postorder {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the postorder array size : ");
        int n1 = scn.nextInt();
        System.out.println("Enter the postorder array elements : ");
        int[] pos = new int[n1];
        for(int i = 0 ; i < n1 ; i++)
        {
            pos[i] = scn.nextInt();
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
        TreeNode root = sol.buildTree(in, pos);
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
