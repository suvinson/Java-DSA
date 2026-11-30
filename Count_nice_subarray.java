import java.util.*;
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return checker(nums, k ) - checker(nums,k - 1);
    }
    private int checker(int[] nums, int k)
    {
        if(k < 0) return 0;
        int count = 0;
        int r = 0 , l = 0;
        int oddCount = 0;
        while( r < nums.length)
        {
            oddCount += (nums[r] % 2);

            while(oddCount > k )
            {
                oddCount -= (nums[l] % 2);
                l++;
            }
            count += (r - l + 1);
            r++;
        }
        return count;
    }
}
public class Count_nice_subarray {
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
        int k = scn.nextInt();
        Solution sol = new Solution();
        int ans = sol.numberOfSubarrays(arr, k);
        System.out.println("The nice subarray count is : " + ans);
    }
}
