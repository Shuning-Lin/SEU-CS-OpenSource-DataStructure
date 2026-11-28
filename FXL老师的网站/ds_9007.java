import java.util.Scanner;
// import java.util.ArrayList;
import java.util.Arrays;
public class ds_9007
{
    public static int key_path(int n, int[][] connection, int[] key_paths)
    {
        if(key_paths[n] != -1)
            return key_paths[n];

        int longest = 0;
        for(int i = 1;i < n;i++)
        {
            if(connection[i][n] == -1)
                continue;
            //if(key_paths[i] == -1)
            //    key_paths[i] = key_path()
            if(key_path(i, connection, key_paths) + connection[i][n] > longest)
                longest = key_paths[i] + connection[i][n];
        }
        key_paths[n] = longest;
        return longest;
    }

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int T; T = in.nextInt();
        for(int i = 0;i < T;i++)
        {
            int n; n = in.nextInt();
            int[][] connection = new int[n+1][n+1];
            int[] key_paths = new int[n+1];
            Arrays.fill(key_paths,-1);
            key_paths[1] = 0;
            for(int j = 1;j < n+1; j++)
            {
                for(int k = 1;k < n+1; k++)
                    connection[j][k] = in.nextInt();
            }
            System.out.println(key_path(n,connection,key_paths));
        }
    }
}