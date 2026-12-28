import java.util.Scanner;
import java.util.ArrayList;

class file
{
    public Boolean flag=false;
    public int id;
    public String name;
    public ArrayList<Integer> son_file = new ArrayList<>();

    file(int id,String name)
    {
        this.id=id;
        this.name=name;
    }

    void add(int id)
    {
        son_file.add(id);
        int n =son_file.size();

        if(n==1)
            return;

        for(int i=n-1;i>0;i--)
        {
            if(son_file.get(i)>son_file.get(i-1))
                break;
            int temp=son_file.get(i);
            son_file.set(i,son_file.get(i-1));
            son_file.set(i-1,temp);
        }
    }

    void show_by_recursion(int j,ArrayList<file> files,int n)
    {
        for(int i=0;i<n;i++)
            System.out.print("****");
        System.out.print(files.get(j).name);
        System.out.println();

        files.get(j).flag=true;
        if(son_file.isEmpty())
            return;

        for(int id:son_file)
            files.get(id).show_by_recursion(id, files, n+1);
        return;
    }
}

public class ds_9023 
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int T = in.nextInt();
        for(int i=0;i<T;i++)
        {
            int n = in.nextInt();
            ArrayList<file> files = new ArrayList<>();
            files.add(new file(0,"Error"));
            for(int j=0;j<n;j++)
            {
                files.add(new file(in.nextInt(),in.next()));
            }
            
            int m = in.nextInt();
            for(int j=0;j<m;j++)
            {
                int a=in.nextInt(),b=in.nextInt();
                files.get(a).add(b);
                files.get(b).flag = true;
            }
            System.out.println("root");
            for(int j=1;j<=n;j++)
            {
                if(files.get(j).flag)
                    continue;
                files.get(j).show_by_recursion(j,files,1);
            }
        }
        return;
    }
}
