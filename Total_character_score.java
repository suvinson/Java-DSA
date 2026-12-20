import java.util.*;
class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        Map<Character, Integer> hs = new HashMap<>();
        for(int i = 0 ; i < word.length() ; i++)
        {
            hs.put(word.charAt(i) , hs.getOrDefault(word.charAt(i) , 0) + 1);
        }
        List<Character> ls = new ArrayList<>();
        for(int i = 0 ; i < chars.length() ; i++)
        {
            ls.add(chars.charAt(i));
        }
        int score = 0;
        for(int i = 0 ; i < chars.length() ; i++)
        {
            char ch = chars.charAt(i);
            int freq = hs.getOrDefault(ch , 0);
            if(ls.contains(ch))
            {
                score += Math.min(freq , limits[i]);
            }
        }
        return score;
    }
}
public class Total_character_score {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the string of word : ");
        String word = scn.next();
        System.out.println("Enter the string of chars : ");
        String chars = scn.next();
        System.out.println("Enter the limits array elements for each char in chars :  ");
        int[] limits = new int[chars.length()];
        for(int i = 0 ; i < chars.length() ; i++)
        {
            limits[i] = scn.nextInt();
        }
        Solution sol = new Solution();
        int ans = sol.calculateScore(word, chars, limits);
        System.out.println("The total score of the character is : " + ans);
    }
}
