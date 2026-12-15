import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
public class ds_9005
{
   public static void main(String[] args)
   {
        Scanner in = new Scanner(System.in);
        int T;T=in.nextInt();
        for(int i=0;i<T;i++)
        {
            String s="";
            s = in.next();
            ArrayList<Integer> failure_function = new ArrayList<>(Collections.nCopies(s.length(), -1));
            for(int j=1;j<s.length();j++)
            {
                if(failure_function.get(j-1)!=-1 && s.charAt(failure_function.get(j-1)+1)==s.charAt(j))
                {
                    failure_function.set(j, failure_function.get(j-1)+1);
                }
                else
                {
                    int temp = failure_function.get(j-1);
                    while(temp!=-1 && s.charAt(temp+1)!=s.charAt(j))
                        temp=failure_function.get(temp);
                    if(s.charAt(temp+1)==s.charAt(j))
                        failure_function.set(j,temp+1);
                }
            }
            System.out.print(-1+" ");
            for(int j=1;j<s.length();j++)
            {
                System.out.print(failure_function.get(j-1)+1+" ");
            }
            System.out.println();
        }
   } 
}
