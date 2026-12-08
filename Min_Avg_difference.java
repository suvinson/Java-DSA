import java.util.*;
class Solution {
    public int minimumAverageDifference(int[] nums) {

        long ans = 0;
        long add = 0;
        for(int i = 0 ; i < nums.length ; i++)
        {
            add += nums[i];
        }
        long avg = Long.MAX_VALUE;
        int index = -1;
        for(int i = 0 ; i < nums.length ; i++)
        {
            ans += nums[i];

            long left = Math.abs(ans / (i + 1));
            long right = (nums.length - i -1) ;
            right = right == 0 ? 0 : (add - ans) / (nums.length - i -1) ;
            long current =  Math.abs(left - right);
            if(current < avg)
            {
                avg = current;
                index = i;
            }
        }
        return index;
    }
}
public class Min_Avg_difference {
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
        int ans = sol.minimumAverageDifference(arr);
        System.out.println("The minimum average difference index is : " + ans);
    }
}
