import java.util.*;
class Solution {
    public int firstMatchingIndex(String s) {
        for(int i = 0 ; i < s.length() ; i++)
        {
            if(s.charAt(i) == s.charAt(s.length() - i - 1))
            {
                return i;
            }
        }
        return -1;
    }
}
public class First_match_char {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the string using samll case letters : ");
        String s = scn.nextLine();
        Solution sol = new Solution();
        int ans = sol.firstMatchingIndex(s);
        System.out.println("The first match small index is : " + ans);
    }
}
