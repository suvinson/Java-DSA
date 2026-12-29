import java.util.*;
class Solution {
    public String reverseVowels(String s) {
        int j = s.length() - 1;
        StringBuilder str = new StringBuilder();
        str.append(s);
        int i = 0;
        while(i < j)
        {
            if((str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u' || str.charAt(i) == 'A' || str.charAt(i) == 'E' || str.charAt(i) == 'I' || str.charAt(i) == 'O' || str.charAt(i) == 'U') && (str.charAt(j) == 'a' || str.charAt(j) == 'e' || str.charAt(j) == 'i' || str.charAt(j) == 'o' || str.charAt(j) == 'u' || str.charAt(j) == 'A' || str.charAt(j) == 'E' || str.charAt(j) == 'I' || str.charAt(j) == 'O' || str.charAt(j) == 'U'))
            {
                char a = str.charAt(j);
                char b = str.charAt(i);
                str.setCharAt(i , a);
                str.setCharAt(j , b);
            }
            if((str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u' || str.charAt(i) == 'A' || str.charAt(i) == 'E' || str.charAt(i) == 'I' || str.charAt(i) == 'O' || str.charAt(i) == 'U') && (str.charAt(j) != 'a' && str.charAt(j) != 'e' && str.charAt(j) != 'i' && str.charAt(j) != 'o' && str.charAt(j) != 'u' && str.charAt(j) != 'A' && str.charAt(j) != 'E' && str.charAt(j) != 'I' && str.charAt(j) != 'O' && str.charAt(j) != 'U'))
            {
                j--;
                continue;
            }
            if((str.charAt(i) != 'a' && str.charAt(i) != 'e' && str.charAt(i) != 'i' && str.charAt(i) != 'o' && str.charAt(i) != 'u' && str.charAt(i) != 'A' && str.charAt(i) != 'E' && str.charAt(i) != 'I' && str.charAt(i) != 'O' && str.charAt(i) != 'U') && (str.charAt(j) == 'a' || str.charAt(j) == 'e' || str.charAt(j) == 'i' || str.charAt(j) == 'o' || str.charAt(j) == 'u' || str.charAt(j) == 'A' || str.charAt(j) == 'E' || str.charAt(j) == 'I' || str.charAt(j) == 'O' || str.charAt(j) == 'U'))
            {
                i++;
                continue;
            }
            
            i++;
            j--;
        }
        return str.toString();
    }
}
public class Reverse_vowels {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the string : ");
        String s = scn.next();
        Solution sol = new Solution();
        String ans = sol.reverseVowels(s);
        System.out.println("After reversing the vowels : " + ans);
    }
}
