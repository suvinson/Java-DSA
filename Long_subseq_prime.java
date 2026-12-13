import java.util.*;
class Solution {
    public int longestGoodSubsequence(int[] nums) {
        List<Integer> ls = new ArrayList<>();
        ls.add(0);
        for(int i = 1 ; i < nums.length ; i++)
        {
            if(check(i - ls.get(ls.size() - 1)))
            {
                ls.add(i);
            }
        }
        return ls.size();
    }
    private boolean check(int num)
    {
        int count = 0;
        for(int i = 1 ; i <= num ; i++)
        {
            if(num % i == 0)
            {
                count++;
            }
        }
        return count == 2 ? true : false;
    }
}
public class Long_subseq_prime {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the array size : ");
        int n = scn.nextInt();
        System.out.println("Enter the array elements : ");
        int[] arr = new int[n];
        for(int i = 0 ; i < n ; i++)
        {
            arr[i] = scn.nextInt();
        }
        Solution sol = new Solution();
        int ans = sol.longestGoodSubsequence(arr);
        System.out.println("The Longest Subsequence With Prime Differences : " + ans);
    }
}
