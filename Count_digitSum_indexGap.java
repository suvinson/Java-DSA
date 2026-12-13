import java.util.*;
class Solution {
    public long countPairs(int[] nums, int d) {
        int[] digit = new int[nums.length];
        Map<Integer ,Long> hs = new HashMap<>(); 
        long count = 0;
        for(int i = 0 ; i < nums.length ; i++)
        {
            digit[i] = check(nums[i]);
        }
        for(int j = d ; j < nums.length; j++)
        {
            int eligibleIndex = j - d;

            hs.put(
                digit[eligibleIndex],
                hs.getOrDefault(digit[eligibleIndex], 0L) + 1
            );
            count += hs.getOrDefault(digit[j], 0L);
        }
        return count;
    }
    private int check(int first)
    {
        int one = 0;
        while(first != 0)
        {
            int rev = first % 10 ;
            one += rev;
            first /= 10;
        }
        return one;
    }
}
public class Count_digitSum_indexGap {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the array size : ");
        int n = scn.nextInt();
        System.out.println("Enter the array elements : ");
        int[] arr = new int[n];
        for(int i = 0 ; i < n ;i++)
        {
            arr[i] = scn.nextInt();
        }
        System.out.println("Enter the difference element : ");
        int d = scn.nextInt();
        Solution sol = new Solution();
        long ans = sol.countPairs(arr, d);
        System.out.println("The Count Pairs With Equal Digit Sum and Index Gap is : " + ans);
    }
}
