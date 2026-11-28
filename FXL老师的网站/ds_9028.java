import java.util.Scanner;
import java.util.ArrayList;
import java.util.Stack;
public class ds_9028 
{
    public static void main(String[] args)  
    {
        Scanner in = new Scanner(System.in);
        int t; t = in.nextInt();
        for(int i = 0;i < t; i++)
        {
            int n,m;
            n = in.nextInt(); m = in.nextInt();
            Stack<Integer> stack = new Stack<Integer>();
            int[] pre_nodes_number = new int[n+1];
            ArrayList<ArrayList<Integer>> pre_nodes = new ArrayList<ArrayList<Integer>>();
            ArrayList<Integer> ans  = new ArrayList<Integer>();
            for(int j = 0; j <= n;j++)
            {
                ArrayList<Integer> temp = new ArrayList<Integer>();
                pre_nodes.add(temp);
            }
            for(int j = 0;j < m;j++)
            {
                int X,Y;
                X = in.nextInt(); Y = in.nextInt();
                pre_nodes.get(X).add(Y);
                pre_nodes_number[Y]++;
            }
            for(int j = 1;j <= n; j++)
            {
                if(pre_nodes_number[j] == 0)
                    stack.push(j);
            }
            while(!stack.isEmpty())
            {
                ans.add(stack.peek());
                int temp = stack.pop();
                for(int k : pre_nodes.get(temp))
                {
                    pre_nodes_number[k]--;
                    if(pre_nodes_number[k] == 0)
                        stack.push(k);
                }
            }
            int flag = 1;
            for(int j = 1;j < n+1; j++)
            {
                if(pre_nodes_number[j] != 0)
                {
                    System.out.println(0);
                    flag = 0;
                    break;
                }
            }
            if(flag == 1)
            {
                for(int j = 0; j < ans.size(); j++)
                    System.out.print(ans.get(j)+" ");
                System.out.println();
            }
        }
    }  
}
