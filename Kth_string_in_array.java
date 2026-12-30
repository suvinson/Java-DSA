import java.util.*;
class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String , Integer> hs = new HashMap<>();
        for(int i = 0 ; i < arr.length ; i++)
        {
            hs.put(arr[i] , hs.getOrDefault(arr[i] , 0) + 1);
        }
        int c = 0;
        for(int i = 0 ; i < arr.length ; i++)
        {
            if(hs.get(arr[i]) == 1)
            {
                c++;
            }
            if(k == c)
            {
                return arr[i];
            }
        }
        return "";
    }
}
public class Kth_string_in_array {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the string array size : ");
        int n = scn.nextInt();
        System.out.println("Enter the string elements : ");
        String[] arr = new String[n];
        for(int i = 0 ; i < n ; i++)
        {
            arr[i] = scn.next();
        }
        System.out.println("Enter the kth element : ");
        int k = scn.nextInt();
        Solution sol = new Solution();
        String ans = sol.kthDistinct(arr, k);
        System.out.println("Kth Distinct String in an Array is : " + ans);
    }
}
