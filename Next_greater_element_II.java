import java.util.*;
class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] arr = new int[nums.length];
        int n = nums.length;
        Stack<Integer> stk = new Stack<>();
        for(int i = 2 * n - 1 ; i >= 0; i--)
        {
            while(!stk.isEmpty() && stk.peek() <= nums[i % n])
            {
                stk.pop();
            }
            if(i < n)
            {
                if(stk.isEmpty())
                {
                    arr[i % n] = -1;
                }
                else
                {
                    arr[ i % n] = stk.peek();
                }
            }
            stk.push(nums[i % n]);
        }
        return arr;
    }
}
public class Next_greater_element_II {
    public static void main(String arg[])
    {
         Scanner scn = new Scanner(System.in);
        System.out.println("Enter the size of the array : ");
        int n1 = scn.nextInt();
        System.out.println("Enter the array elements : ");
        int[] arr1 = new int[n1]; 
        for(int i=0;i<n1;i++)
        {
            arr1[i] = scn.nextInt();
        }
        Solution sol = new Solution();
        int[] result = sol.nextGreaterElements(arr1);
        System.out.println("The next greater element");
        for(int i =0;i<result.length;i++)
        {
            System.out.print(result[i] + " ");
        }
    }
}
