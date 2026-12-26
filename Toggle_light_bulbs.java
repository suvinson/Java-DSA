import java.util.*;
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int count = 1 ; 
        List<Integer> ls = new ArrayList<>();
        Collections.sort(bulbs);
        for(int i = 0 ; i < bulbs.size() - 1 ; ++i)
        {
            if(bulbs.get(i + 1).equals(bulbs.get(i)))
            {
                ++count;
            }
            else
            {
                if((count & 1) != 0)
                {
                    ls.add(bulbs.get(i));
                }
                count = 1;  
            }
            
        }
        if((count & 1) != 0)
        {
            ls.add(bulbs.get(bulbs.size() - 1));
        }
        return ls;
        /* List<Integer> ls = new ArrayList<>();
        for(int i = 0 ; i < bulbs.size() ; i++)
        {
            if(!ls.contains(bulbs.get(i)))
            {
                ls.add(bulbs.get(i));
            }
            else
            {
                ls.remove(bulbs.get(i));
            }
        }
        Collections.sort(ls);
        return ls; */
    }
}
public class Toggle_light_bulbs {
    public void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the array size : ");
        int n = scn.nextInt();
        System.out.println("Enter the array elements : ");
        List<Integer> ls = new ArrayList<>();
        for(int i = 0 ; i < n ; i++)
        {
            ls.add(scn.nextInt());
        }
        Solution sol = new Solution();
        List<Integer> ans = sol.toggleLightBulbs(ls);
        System.out.println("The toggled bubls are : " + ans);
    }
}
