import java.util.*;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i = 0 ; i < nums.length ; i++)
        {
            for(int j = i + 1; j < nums.length ; j++)
            {
                if(nums[i] + nums[j] == target)
                {
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
    }
}
public class Two_sum {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the array size : ");
        int n = scn.nextInt();
        System.out.println("Enter the array element : ");
        int[] arr = new int[n];
        for(int i = 0 ; i < n ; i++)
        {
            arr[i] = scn.nextInt();
        }
        System.out.println("Enter the target : ");
        int target = scn.nextInt();
        Solution sol = new Solution();
        int[] ans = sol.twoSum(arr, target);
        System.out.println("The target element's index is : " + ans[0] + " , " + ans[1]);
    }
}
