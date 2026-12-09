import java.util.LinkedList;
import java.util.Queue;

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
class Pair
{
    TreeNode node;
    int num;
    Pair(TreeNode _node, int _num)
    {
        node = _node;
        num = _num;
    }
}
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        int maxi = 0;
        Queue<Pair> que = new LinkedList<>();
        que.offer(new Pair(root,0));
        while(!que.isEmpty())
        {
            int first = 0;
            int last = 0;
            int n = que.size();
            int min = que.peek().num;
            for(int i = 0 ; i < n ; i++)
            {
                int curr = que.peek().num - min;
                TreeNode node = que.peek().node;
                que.poll();
                if(i == 0)
                {
                    first = curr;
                }
                if(i == n - 1)
                {
                    last = curr;
                }
                if(node.left != null)
                {
                    que.offer(new Pair(node.left , curr * 2 + 1));
                }
                if(node.right != null)
                {
                    que.offer(new Pair(node.right , curr * 2 + 2));
                }
            }
            maxi = Math.max(maxi , last - first + 1);
           
        }
        return maxi;
    }
}
public class Max_width_BT {
    public static void main(String arg[])
    {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(3);
        root.right = new TreeNode(2);
        root.left.left = new TreeNode(5);
        root.left.right = new TreeNode(3);
        root.right.right = new TreeNode(9);
        Solution sol = new Solution();
        int ans = sol.widthOfBinaryTree(root);
        System.out.println("The maximum width of the binary tree is : " + ans);
    }
}
