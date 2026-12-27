import java.util.*;
class Solution {
    public String trafficSignal(int timer) {
        if(timer == 0)
        {
            return "Green";
        }
        if(timer == 30 )
        {
            return "Orange";
        }
        if(timer > 30 && timer <= 90)
        {
            return "Red";
        }
        return "Invalid";
    }
}
public class Traffic_signal_color {
    public void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the number (0 - Green , 30 - Orange , 30 < n >= 90 - Red , otherwise invalid): ");
        int n = scn.nextInt();
        Solution sol = new Solution();
        String ans = sol.trafficSignal(n);
        System.out.println("The current signal is : " + ans);
    }
}
