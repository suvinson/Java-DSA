import java.util.*;
class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode(int x) { val = x; }
  }
class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder s = new StringBuilder();
        if(root == null)
            return "";
        Queue<TreeNode> que = new LinkedList<>();
        que.offer(root);
        while(!que.isEmpty())
        {
            TreeNode node = que.poll();
            if(node == null)
            {
                s.append("n ");
                continue;
            }
            s.append(node.val + " ");
            que.offer(node.left);
            que.offer(node.right);
        }
        return s.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data == "") return null;
        Queue<TreeNode> que = new LinkedList<>();
        String[] values = data.split(" ");
        TreeNode root = new TreeNode(Integer.parseInt(values[0]));
        que.offer(root);
        for(int i = 1 ; i < values.length ; i++)
        {
            TreeNode node = que.poll();
            if(!values[i].equals("n"))
            {
                TreeNode left = new TreeNode(Integer.parseInt(values[i]));
                node.left = left;
                que.offer(left);
            }
            if(!values[++i].equals("n"))
            {
                TreeNode right = new TreeNode(Integer.parseInt(values[i]));
                node.right = right;
                que.offer(right);
            }
        }
        return root;
    }
}
public class Serialize_deserialize {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(5);

        Codec ser = new Codec();
        Codec deser = new Codec();

        // Serialize
        String data = ser.serialize(root);
        System.out.println("Serialized Tree: " + data);

        // Deserialize
        TreeNode ans = deser.deserialize(data);

        System.out.println("Deserialized Tree (Level Order):");
        printTree(ans);
    }
    public static void printTree(TreeNode root) {
        if (root == null) return;

        Queue<TreeNode> que = new LinkedList<>();
        que.offer(root);

        while (!que.isEmpty()) {
            TreeNode node = que.poll();

            if (node == null) {
                System.out.print("n ");
                continue;
            }

            System.out.print(node.val + " ");
            que.offer(node.left);
            que.offer(node.right);
        }
    }
}
