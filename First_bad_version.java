import java.util.*;
/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */
class VersionControl 
{
    static int bad;
    public static boolean isBadVersion(int version)
    {
        return version >= bad;
    }
}
class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        if(n == 1)
        {
            return 1; 
        }
        int mid = 0;
        int low = 1;
        int high = n;
        while(low < high)
        {
            mid = low + (high - low) / 2;
            if(!isBadVersion(mid))
            {
                low = mid + 1;
            }
            else if(isBadVersion(mid))
            {
                high = mid;
            }
        }
        return low;
    }
}
public class First_bad_version {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the nth number : ");
        int n = scn.nextInt();
        System.out.println("Enter the first bad version number from 1 to n : ");
        VersionControl.bad = scn.nextInt();
        Solution sol = new Solution();
        int ans = sol.firstBadVersion(n);
        System.out.println("The first bad version is : " + ans);
    }
}
