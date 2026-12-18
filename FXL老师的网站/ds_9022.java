import java.util.Scanner;
import java.util.Stack;
public class ds_9022 
{
    public static void main()
    {
        Scanner in = new Scanner(System.in);
        int T;T=in.nextInt();
        for(int i=0;i<T;i++)
        {
            String str;
            str=in.next();
            Stack<Character> stack = new Stack<>();
            int j;
            for(j=0;j<str.length();j++)
            {
                if(str.charAt(j)=='(' || str.charAt(j)=='[' || str.charAt(j)=='{')
                {
                    stack.push(str.charAt(j));
                }
                else if(stack.empty())
                {
                    System.out.println(0);
                    break;
                }
                else
                {
                    if(str.charAt(j)==')' && stack.pop()=='(' 
                      || str.charAt(j)==']' && stack.pop()=='['
                      || str.charAt(j)=='}' && stack.pop()=='{')
                        continue;
                    System.out.println(0);
                    break;
                }
            }
            if(j==str.length())
            {
               if(stack.empty())
                System.out.println(1);
               else
                System.out.println(0);
            }
        }
        in.close();
    }
}