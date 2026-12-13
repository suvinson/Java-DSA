import java.util.*;
class Solution {
    public String replaceDigits(String s) {
        String ans = "";
        for(int i = 0 ; i < s.length() ; i++)
        {
            if(i % 2 == 1)
            {
                ans += (char) (ans.charAt(ans.length() - 1) + (s.charAt(i) - '0'));
            }
            else
            {
                ans += s.charAt(i);
            }
        }
        return ans;
    }
}
public class Replace_all_digits_with_character {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the string it should be one char one digit : ");
        String s = scn.nextLine();
        Solution sol = new Solution();
        String ans = sol.replaceDigits(s);
        System.out.println("After the replacement : " + ans);
    }
}
