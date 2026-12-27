import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

class tree_node1
{
    public int id;
    public int son_node;
    public int bro_node;

    tree_node1(int id, int son_node, int bro_node)
    {
        this.id=id;
        this.son_node=son_node;
        this.bro_node=bro_node;
    }
}

class degree
{
    public int count(ArrayList<tree_node1> tree, int id)
    {
        if(tree.get(id).son_node==-1)
            return 0;
        int n=1, temp=tree.get(tree.get(id).son_node).bro_node;
        while(temp!=-1)
        {
            temp=tree.get(temp).bro_node;
            n++;
        }
        return n;
    }
}

public class ds_9026
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int T;T=in.nextInt();
         
        for(int i=0;i<T;i++)
        {
            int n;n=in.nextInt();
            ArrayList<tree_node1> tree = new ArrayList<>();
            ArrayList<Integer> num=new ArrayList<>();
            tree.add(new tree_node1(-1, -1, -1));
            num.add(0);

            for(int j=0;j<n;j++)
                tree.add(new tree_node1(in.nextInt(),in.nextInt(),in.nextInt()));

            for(int j=1;j<=n;j++)
                num.add(new degree().count(tree,j));

            System.out.println(Collections.max(num));

        }
    }
}
