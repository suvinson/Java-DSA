import java.util.*;
class Solution {
    public int bulbSwitch(int n) {
        if(n == 0)
            return 0;
        
        int ans = (int) Math.sqrt(n);
        return ans;
    }
}
public class Bulb_switch {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the nth round : ");
        int n = scn.nextInt();
        Solution sol = new Solution();
        int ans = sol.bulbSwitch(n);
        System.out.println("The final on bulb's total is : " + ans);
    }
}
