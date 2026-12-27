import java.util.Scanner;
import java.util.ArrayList;

class tree_node
{
    public int id;
    public int son_node;
    public int bro_node;

    tree_node(int id, int son_node, int bro_node)
    {
        this.id=id;
        this.son_node=son_node;
        this.bro_node=bro_node;
    }
}

class depth
{
    public int deepseek(ArrayList<tree_node> tree, int id)
    {
        //Assume id=1 is the root;
        int son=1,bro=0;
        if(tree.get(id).son_node!=-1)
         son=1+deepseek(tree, tree.get(id).son_node);
        if(tree.get(id).bro_node!=-1)
            bro=deepseek(tree, tree.get(id).bro_node);
        
        int result=Math.max(son,bro);
        return result;
    }
}

public class ds_9025
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int T;T=in.nextInt();
         
        for(int i=0;i<T;i++)
        {
            int n;n=in.nextInt();
            ArrayList<tree_node> tree = new ArrayList<>();
            tree.add(new tree_node(-1, -1, -1));

            for(int j=0;j<n;j++)
                tree.add(new tree_node(in.nextInt(),in.nextInt(),in.nextInt()));

            System.out.println(new depth().deepseek(tree,1));
        }
    }
}
