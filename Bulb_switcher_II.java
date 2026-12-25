import java.util.*;
class Solution {
    public int flipLights(int n, int m) {
        n = Math.min(n , 3);
        if(m == 0)
            return 1;
        if(m == 1)
            return n == 1 ? 2 : n == 2 ? 3 : 4;
        if(m == 2)
            return n == 1 ? 2 : n == 2 ? 4 : 7;
        return n == 1 ? 2 : n == 2 ? 4 : 8;
    }
}
public class Bulb_switcher_II {
    public void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the nth bulb : ");
        int n = scn.nextInt();
        System.out.println("Enter the presses times : ");
        int m = scn.nextInt();
        Solution sol = new Solution();
        int ans = sol.flipLights(n, m);
        System.out.println("The total different patters are : " + ans);
    }
}
