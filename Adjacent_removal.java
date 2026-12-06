import java.util.*;
class Solution {
    public String resultingString(String str) {
        if(str.length() == 1)
            return str;
        Stack<Character> stk = new Stack<>();
        for(int i = 0 ; i < str.length() ; i++)
        {
            boolean check = false;
            if(!stk.isEmpty() && ((stk.peek() + 1 == str.charAt(i) || stk.peek() - 1 == str.charAt(i)) || ((stk.peek() == 'z' && str.charAt(i) == 'a') || (stk.peek() == 'a' && str.charAt(i) == 'z'))))
            {
                if(!stk.isEmpty() && (stk.peek() + 1 == str.charAt(i) || stk.peek() - 1 == str.charAt(i) || ((stk.peek() == 'z' && str.charAt(i) == 'a') || (stk.peek() == 'a' && str.charAt(i) == 'z'))))
                {
                    stk.pop();
                }
                check = true;
            }
            if(!check)
                stk.push(str.charAt(i));
        }
        StringBuilder s = new StringBuilder();

        while (!stk.isEmpty()) 
        {
            s.append(stk.pop());
        }
        return s.reverse().toString();
    }
}

public class Adjacent_removal {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the string a - z : ");
        String s = scn.nextLine();
        Solution sol = new Solution();
        String ans = sol.resultingString(s);
        System.out.println(ans);
    }
}
