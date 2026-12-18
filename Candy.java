import java.util.*;
class Solution {
    public int candy(int[] ratings) {
        int sum = 1;
        int i = 1;
        while(i < ratings.length)
        {
            if(ratings[i] == ratings[i - 1])
            {
                sum += 1;
                i++;
                continue;
            }
            int peak = 1;
            while(i < ratings.length && ratings[i] > ratings[i - 1])
            {
                peak += 1;
                sum += peak;
                i++;
            } 
            int down = 1;
            while(i < ratings.length && ratings[i] < ratings[i - 1])
            {
                sum += down;
                down += 1;
                i++;
            }
            if(peak < down)
            {
                sum += ( down - peak );
            }
        }
        return sum;
    }
}

// Brute force 
/* if(ratings.length == 1)
            return 1;
        int ans = 0;
        int[] arr1 = new int[ratings.length];
        int[] arr2 = new int[ratings.length];
        arr1[0] = 1;
        arr2[ratings.length - 1] = 1;
        for(int i=1;i<ratings.length;i++)
        {
            if(ratings[i] > ratings[i - 1])
            {
                arr1[i] = arr1[i - 1 ] + 1;
            }
            else
            {
                arr1[i] = 1;
            }
        }
        for(int i=ratings.length - 2;i>=0;i--)
        {
            if( ratings[i] > ratings[i + 1])
            {
                arr2[i] = arr2[i + 1] + 1;
            }
            else
            {
                arr2[i] = 1;
            }
        }
        for(int i=0;i<ratings.length;i++)
        {
            if(arr1[i] > arr2[i])
            {
                ans += arr1[i];
            }
            else
            {
                ans += arr2[i];
            }
        }
        return ans; */

        //better code 
        /* if(ratings.length == 1)
            return 1;
        int[] arr1 = new int[ratings.length];
        arr1[0] = 1;
        for(int i=1;i<ratings.length;i++)
        {
            if(ratings[i] > ratings[i - 1])
            {
                arr1[i] = arr1[i - 1 ] + 1;
            }
            else
            {
                arr1[i] = 1;
            }
        }
        int curr = 1 , right = 1;
        int ans = Math.max(1,arr1[arr1.length - 1]);
        for(int i=ratings.length - 2;i>=0;i--)
        {
            if( ratings[i] > ratings[i + 1])
            {
                curr = right +  1 ;
                right = curr;
            }
            else
            {
                curr = 1;
                right = curr;
            }
            ans += Math.max(arr1[i],curr);
        }
        return ans; */
public class Candy {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the array size : ");
        int n = scn.nextInt();
        System.out.println("Enter the array elements : ");
        int[] arr = new int[n];
        for(int i=0 ; i < n ; i++ )
        {
            arr[i] = scn.nextInt();
        }
        Solution sol = new Solution();
        int ans = sol.candy(arr);
        System.out.println("Sum of candies : " + ans);
    }
}
