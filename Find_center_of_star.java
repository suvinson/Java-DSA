import java.util.*;
class Solution {
    public int findCenter(int[][] edges) {
        int one = -1;
        int zero = -1;
        for(int i = 0 ; i < edges.length ; i++)
        {
            for(int j = 0 ; j < 2 ; j++)
            {
                if(one != -1 && one == edges[i][j])
                {
                    return one;
                }
                if(zero != -1 && zero == edges[i][j])
                {
                    return zero;
                }
                one = edges[i][j];
                zero = edges[i][j];
            }
        }
        return zero;
    }
}
public class Find_center_of_star {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the array size : ");
        int n = scn.nextInt();
        System.out.println("Enter the 2D-array elements (row size is always 2) : ");
        int[][] edges = new int[n][2];
        for(int i = 0 ; i < n ; i++)
        {
            for(int j = 0 ; j < 2 ; j++)
            {
                edges[i][j] = scn.nextInt();
            }
        }
        Solution sol = new Solution();
        int ans = sol.findCenter(edges);
        System.out.println("The center of the star is : " + ans);
    }
}
