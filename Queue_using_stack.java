import java.util.*;
class MyQueue {

    private Stack<Integer> stk;
    public MyQueue() {
        stk = new Stack<>();
    }
    
    public void push(int x) {
        Stack<Integer> s = new Stack<>();
        while(!stk.isEmpty())
        {
            s.push(stk.pop());
        }
        if(stk.isEmpty())
        {
            stk.push(x);
        }
        while(!s.isEmpty())
        {
            stk.push(s.pop());
        }

    }
    
    public int pop() {
        return stk.pop();
    }
    
    public int peek() {
        return stk.peek();
    }
    
    public boolean empty() {
        return stk.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */
public class Queue_using_stack {
    public static void main(String arg[])
    {
        Scanner scn = new Scanner(System.in);
        MyQueue obj = new MyQueue();
        int ch;
        System.out.println(" 1 . Push , 2 . Pop , 3 . peek , 4 . Empty : ");
        do
        {
            System.out.println("Enter your choice : " );
            ch = scn.nextInt();
            switch(ch)
            {
                case 1 : 
                {
                    System.out.println("Enter the element to push : ");
                    int x = scn.nextInt();
                    obj.push(x);
                    continue;
                }
                case 2 : 
                {
                    System.out.println("The popped element : " + obj.pop());
                    continue;
                }
                case 3 : 
                {
                    System.out.println("The peek element is : " + obj.peek());
                    continue;
                }
                case 4 : 
                {
                    System.out.println("The queue is : " + obj.empty());
                    continue;
                }
            }
        }while(ch != 4);
    }
}
