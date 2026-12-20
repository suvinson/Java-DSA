import java.util.*;
class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans = 0;
        int count = 0;
        for(int i = 0 ; i < nums.length ; i++)
        {
            if(i > 0 && nums[i] == nums[i - 1])
            {
                count++;
            }
            else
            {
                count = 1;
            }
            ans += count;
        }
        return ans;
    }
}
public class Sum_subarray_extrem_III {
    public void main(String arg[])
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
        long ans = sol.extremumRatioSum(arr);
        System.out.println("The Sum of Subarray Extremum Ratios III : " + ans);
    }
}
