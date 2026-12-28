import java.util.*;
class Solution {
    public String gcdOfStrings(String str1, String str2) {
        StringBuilder one = new StringBuilder();
        one.append(str1);
        one.append(str2);
        StringBuilder two = new StringBuilder();
        two.append(str2);
        two.append(str1);
        
        if(!one.toString().equals(two.toString()))
        {
            return "";
        }
        int gcd = check(Math.max(str1.length() , str2.length()) , Math.min(str1.length() , str2.length()));
        StringBuilder str = new StringBuilder();
        for(int i = 0 ; i < gcd ; i++)
        {
            str.append(str1.charAt(i));
        }
        return str.toString();
    }
    private int check(int maxi , int mini)
    {
        while(mini != 0)
        {
            int temp = mini;
            mini = maxi % mini;
            maxi = temp;
        }
        return maxi;
    }
}
public class GCD_string {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the first string : ");
        String str1 = scn.next();
        System.out.println("Enter the second string : ");
        String str2 = scn.next();
        Solution sol = new Solution();
        String ans = sol.gcdOfStrings(str1, str2);
        if(ans == "")
        {
            System.out.println("There is no greatest common divisor among the string : " + ans);
        }
        else
        {
            System.out.println("The greatest common divisor is : " + ans);
        }
    }
}
