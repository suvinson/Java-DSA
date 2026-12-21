import java.util.*;
class Solution
{
    public int rangeXor(int n)
    {
        if(n % 4 == 1)
        {
            return 1;
        }
        else if(n % 4 == 2)
        {
            return n + 1;
        }
        else if(n % 4 == 3)
        {
            return 0;
        }
        else
        {
            return n;
        }
    }
}
public class Range_of_xor {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = scn.nextInt();
        Solution sol = new Solution();
        int ans = sol.rangeXor(n);
        System.out.println("The xor range is : " + ans);
    }
}
