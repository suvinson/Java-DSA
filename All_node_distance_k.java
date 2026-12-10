import java.util.*;
class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode(int x) { val = x; }
  }
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode , TreeNode> parent = new HashMap<>();
        check(root , parent , root);
        Map<TreeNode , Boolean> visited = new HashMap<>();
        Queue<TreeNode> que = new LinkedList<>();
        que.offer(target);
        visited.put(target, true);
        int val = 0;
        while(!que.isEmpty())
        {
            int size = que.size();
            if(val == k)
            {
                break;
            }
            val++;
            for(int i = 0 ; i < size; i++)
            {
                TreeNode current = que.poll();
                if(current.left != null && visited.get(current.left) == null)
                {
                    que.offer(current.left);
                    visited.put(current.left , true);
                }
                if(current.right != null && visited.get(current.right) == null)
                {
                    que.offer(current.right);
                    visited.put(current.right , true);
                }
                if(parent.get(current) != null && visited.get(parent.get(current)) == null)
                {
                    que.offer(parent.get(current));
                    visited.put(parent.get(current) , true);
                }
            }
        }
        List<Integer> ls = new ArrayList<>();
        while(!que.isEmpty())
        {
            TreeNode current = que.poll();
            ls.add(current.val);
        }
        return ls;
    }
    private void check(TreeNode root ,  Map<TreeNode,TreeNode> parent , TreeNode target)
    {
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty())
        {
            TreeNode current = q.poll();
            if(current.left != null)
            {
                parent.put(current.left ,current);
                q.offer(current.left);
            }
            if(current.right != null)
            {
                parent.put(current.right ,current);
                q.offer(current.right);
            }
        }   
    }
}
public class All_node_distance_k {
    public static void main(String arg[])
    {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);

        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);

        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);
        Solution sol = new Solution();
        TreeNode target = root.left;
        int k = 2;
        List<Integer> ans = sol.distanceK(root, target, k);
        System.out.println("All Nodes Distance K in Binary Tree : " + ans);
    }
}
