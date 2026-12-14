import java.util.*;
class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return checker(nums,goal) - checker(nums,goal - 1); 
    }
    private int checker(int[] nums, int goal)
    {
        if(goal < 0 ) return 0;
        int count = 0;
        int r = 0 , l = 0;
        int sum = 0;
        while(r < nums.length)
        {
            sum += nums[r];
            while(sum > goal)
            {
                sum -= nums[l];
                l++;
            }
            count = count + (r - l + 1);
            r++;
        }
        return count;
    }
}
public class Binary_subarray {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the array size : ");
        int n = scn.nextInt();
        System.out.println("Enter the array elements : ");
        int[] arr = new int[n];
        for(int i=0 ; i < n ; i++)
        {
            arr[i] = scn.nextInt();
        }
        System.out.println("Enter the goal number : ");
        int goal = scn.nextInt();
        Solution sol = new Solution();
        int ans = sol.numSubarraysWithSum(arr, goal);
        System.out.println("The binary subarray sum is : " + ans);
    }
}
