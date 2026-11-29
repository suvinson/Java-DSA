import java.util.*;
class Solution {
    public int findMirrorException(int[] nums) {
        List<Integer> ls = new ArrayList<>();
        for(int i = 0 ; i < nums.length ; i++)
        {
            ls.add(nums[i]);
        }
        for(int i = 0 ; i < nums.length ; i++)
        {
            int ans = check(nums[i]);
            if(!ls.contains(ans))
            {
                return nums[i];
            }
        }
        return -1;
    }
    private int check(int arr)
    {
        int ans = 0;
        while(arr != 0)
        {
            int rev = arr % 10;
            ans = ans * 10 + rev;
            arr = arr / 10;
        }
        return ans;
    }
}
public class Find_mirror_exception {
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
        int ans = sol.findMirrorException(arr);
        System.out.println("The mirror exception is : " + ans);
    }
}
