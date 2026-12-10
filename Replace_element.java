import java.util.*;
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer , Integer> ls = new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++)
        {
            ls.put(nums[i] , i);
        }
        for(int i = 0 ; i < operations.length ; i++)
        {
            int oldVal = operations[i][0];
            int newVal = operations[i][1];

            int index = ls.get(oldVal);

            nums[index] = newVal;

            ls.remove(oldVal);
            ls.put(newVal, index);
        }
        return nums;
    }
}
public class Replace_element {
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
        System.out.println("Enter the row size : ");
        int row = scn.nextInt();
        System.out.println("The row size is always 2 ");
        System.out.println("Enter the 2D elements : ");
        int[][] num = new int[row][2];
        for(int i = 0 ; i < row ; i++)
        {
            for(int j = 0 ; j < 2 ; j++)
            {
                num[i][j] = scn.nextInt();
            }
        }
        Solution sol = new Solution();
        int[] ans = sol.arrayChange(arr, num);
        System.out.println("Array after replacement : ");
        for(int i = 0 ; i < ans.length ; i++)
        {
            System.out.print(ans[i] + " ");
        }
    }
}
