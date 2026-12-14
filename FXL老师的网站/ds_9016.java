import java.util.Scanner;
import java.util.ArrayList;
class tuple
{
    public int r,c,n;
    tuple(int r,int c,int n)
    {
        this.r=r;
        this.c=c;
        this.n=n;
    }
}
class sparse_matrix
{
    public int rows,cols,n;
    public  ArrayList<tuple> data = new ArrayList<>();
    sparse_matrix(int rows,int cols,int n)
    {
        this.rows=rows;
        this.cols=cols;
        this.n=n;
    }
    void add_element(tuple element)
    {
        data.add(element);
    }
    int[] calcute_start_position()
    {
        int[] number_in_column = new int[cols];
        int[] start_position = new int[cols];
        for(tuple e : this.data)
            number_in_column[e.c]++;
        for(int i=1;i<this.cols;i++)
            start_position[i]=start_position[i-1]+number_in_column[i-1];
        return start_position;
    }
    tuple[] fast_transpose()
    {
        this.data.sort((a, b) -> a.r != b.r ? Integer.compare(a.r, b.r) : Integer.compare(a.c, b.c));
        int[] start_position=calcute_start_position();
        tuple[] result = new tuple[this.n];
        for(tuple e : this.data)
        {
            result[start_position[e.c]]=new tuple(e.c,e.r,e.n);
            start_position[e.c]++;
        }
        return result;
    }
}
public class ds_9016 
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int T = in.nextInt();
        for(int i=0;i<T;i++)
        {
            int rows,cols,n;
            rows=in.nextInt();
            cols=in.nextInt();
            n=in.nextInt();
            sparse_matrix matrix = new sparse_matrix(rows+1, cols+1, n);
            for(int j=0;j<n;j++)
            {
                tuple element = new tuple(in.nextInt(),in.nextInt(),in.nextInt());
                matrix.add_element(element);
            }
            tuple[] result = matrix.fast_transpose();
            System.out.println(cols+" "+rows+" "+n);
            for(tuple e: result)
            {
                System.out.println(e.r+" "+e.c+" "+e.n);
            }
        }
        in.close();
    }    
}
