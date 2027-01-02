import java.util.*;
class Solution {
    public int secondHighest(String s) {

        int first = -1;
        int second = -1;
        for(int i = 0 ; i < s.length() ; i++)
        {
            if(Character.isDigit(s.charAt(i)))
            {
                int num = s.charAt(i) - '0';
                if(num > first)
                {
                    second = first;
                    first = num;
                }
                else if(num < first && num > second)
                {
                    second = num;
                }
            }
        }
        return second;


        /* List<Integer> ls = new ArrayList<>();
        for(int i = 0 ; i < s.length() ; i++)
        {
            if(Character.isDigit(s.charAt(i)))
            {
                int num = s.charAt(i) - '0';
                if(!ls.contains(num))
                {
                    ls.add(num);
                }
            }
        }
        Collections.sort(ls);
        if(ls.size() <= 1)
        {
            return -1;
        }
        if( (ls.size() >= 2) && (ls.get(ls.size() - 1) != ls.get(ls.size() - 2)))
        {
            return ls.get(ls.size() - 2);
        }
        else
        {
            return -1;
        } */
    }
}
public class Second_largest_digit {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the string value (alphanumeric) : ");
        String s = scn.next();
        Solution sol = new Solution();
        int ans = sol.secondHighest(s);
        System.out.println("The second largest number is : " + ans);
    }
}
