import java.util.*;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i = 0 ;
        int j = nums.length - 1;
        while( i < j)
        {
            if(nums[i] + nums[j] == target)
            {
                return new int[]{i + 1 , j + 1};
            }
            if(nums[i] + nums[j] > target)
            {
                j--;
            }
            if(nums[i] + nums[j] < target)
            {
                i++;
            }
        }
        return new int[]{};
    }
}
public class Two_sum_II {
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
        System.out.println("Enter the target value : ");
        int target = scn.nextInt();
        Solution sol = new Solution();
        int[] ans = sol.twoSum(arr, target);
        System.out.println("The two sum index(index is in 1' based ) is : " +"["+ ans[0] + "," + ans[1]+"]");
    }
}
