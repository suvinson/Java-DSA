import java.util.*;
class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] up = new int[nums.length];
        for(int i = 0 ; i < nums.length ; i++)
        {
            up[i] = nums[i];
        }
        while(k != 0)
        {
            for(int i = 0 ; i < nums.length ; i++)
            {
                if(i > 0 && nums[i] > nums[i - 1])
                {
                    up[i] = up[i] + 1;
                }
                if(i < nums.length - 1 && nums[i] <= nums[i + 1])
                {
                    up[i] = up[i] - 1;
                }
            }
            for(int i = 0 ; i < nums.length ; i++)
            {
                nums[i] = up[i];
            }
            k--;
        }
        return nums;
    }
}
public class K_step_array_simulation {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the array size : ");
        int n = scn.nextInt();
        System.out.println("Enter the array values : ");
        int[] arr = new int[n];
        for(int i = 0 ; i < n ; i++)
        {
            arr[i] = scn.nextInt();
        }
        System.out.println("Enter the kth value : ");
        int k = scn.nextInt();
        Solution sol = new Solution();
        int[] ans = sol.simulateArray(arr, k);
        System.out.println("After k-step array simulation the array values are : ");
        for(int i = 0 ; i < n ; i++)
        {
            System.out.print(ans[i] + " ");
        }

    }
}
