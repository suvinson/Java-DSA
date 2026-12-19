import java.util.*;
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder ans = new StringBuilder();
        for(int i = 0 ; i < words.length ; i++ )
        {
            ans.append(words[i]);
            if(ans.length() <=  s.length())
            {
                if(s.equals(ans.toString()))
                {
                    return true;
                }
            }
        }
        return false;
    }
}
public class String_is_prefix_array {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the string : ");
        String s = scn.nextLine();
        System.out.println("Enter the string array size : ");
        int n = scn.nextInt();
        System.out.println("Enter the string array elements : ");
        String[] words = new String[n];
        for(int i = 0 ; i < n ; i++)
        {
            words[i] = scn.next();
        }
        Solution sol = new Solution();
        boolean ans = sol.isPrefixString(s, words);
        if(ans)
        {
            System.out.println("The string is a prefix array ");
        }
        else
        {
            System.out.println("The string is not a prefix array ");
        }
    }
}
