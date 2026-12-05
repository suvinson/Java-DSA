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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ls = new ArrayList<>();
        Queue<TreeNode> que = new LinkedList<>();
        if(root == null)
        {
            return ls;
        }
        que.offer(root);
        int flag = 0 ;
        while(!que.isEmpty())
        {
            List<Integer> sub = new ArrayList<>();
            int len = que.size();
            if(flag == 0)
            {
                for(int i = 0 ; i < len ; i++)
                {
                    if(que.peek().left != null)
                    {
                        que.offer(que.peek().left);
                    }
                    if(que.peek().right != null)
                    {
                        que.offer(que.peek().right);
                    }
                    sub.add(que.poll().val);
                    flag = 1;
                }
            }
            else
            {
                for(int i = 0  ; i < len  ; i++)
                {
                    if(que.peek().left != null)
                    {
                        que.offer(que.peek().left);
                    }
                    if(que.peek().right != null)
                    {
                        que.offer(que.peek().right);
                    }
                    sub.add(que.poll().val);
                    flag = 0;
                }
                Collections.reverse(sub);
            }
            ls.add(sub);
        }
        return ls;
    }
}

public class Binary_tree_zig_zag {
    public static void main(String[] args) {
    Scanner scn = new Scanner(System.in);

    System.out.print("Enter root value (-1 for null): ");
    int value = scn.nextInt();

    TreeNode root = null;

    if (value != -1) {
        root = new TreeNode(value);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            System.out.print("Enter left child of " + current.val + " (-1 for null): ");
            int left = scn.nextInt();

            if (left != -1) {
                current.left = new TreeNode(left);
                queue.offer(current.left);
            }

            System.out.print("Enter right child of " + current.val + " (-1 for null): ");
            int right = scn.nextInt();

            if (right != -1) {
                current.right = new TreeNode(right);
                queue.offer(current.right);
            }
        }
    }

    Solution sol = new Solution();
    List<List<Integer>> result = sol.zigzagLevelOrder(root);

    System.out.println("Zigzag Level Order Traversal: " + result);

    scn.close();
}
}
