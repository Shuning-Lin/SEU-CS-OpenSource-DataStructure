import java.io.*;
import java.util.HashMap;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;
class information implements Serializable
{
    public String name="";
    public double score;
    String preparation = "abcdefghijklmnopqrstuvwxyz";
    information()
    {
        Random random = new Random();
        this.name = this.name + Character.toUpperCase(this.preparation.charAt(random.nextInt(26)));
        for(int i=0;i<2+random.nextInt(10);i++)
            this.name = this.name+this.preparation.charAt(random.nextInt(26));
        this.score = random.nextInt(1001)/10.0;
    }
}

class id_generate
{
    public ArrayList<Integer> generate(int n)
    {
        ArrayList<Integer> possible_id = new ArrayList<>();
        for(int i=71108101;i < 71125333;i++)
        {
            if(i/100%10!=0 && i%100!=0)
                possible_id.add(i);
        }
        Collections.shuffle(possible_id);
        return new ArrayList<>(possible_id.subList(0,n));
    }
}

public class Ex2 
{
    public static void main(String[] args) throws Exception
    {
        File path = new File("scores.obj");
        HashMap<Integer,information> table = new HashMap<>();

        // 采用以下方式存储信息，题目给的方式太无聊了，所以我稍微换了以下:)
        information boss = new information();
        boss.name = "shuning_lin";
        boss.score = 999;
        table.put(213251799,boss);

        id_generate generater = new id_generate();
        ArrayList<Integer> ids = generater.generate(1000);
        for(int i=0;i<1000;i++)
            table.put(ids.get(i),new information());

        try(ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(path)))
        {
            output.writeObject(table);
        }
        try(ObjectInputStream input = new ObjectInputStream(new FileInputStream(path)))
        {
            Object input_to_memory = input.readObject();
            HashMap<Integer,information> data = (HashMap<Integer,information>) input_to_memory;
            
            for(Integer id : data.keySet())
                System.out.println("学号:"+id+" 姓名:"+data.get(id).name+" 成绩:"+data.get(id).score);
        }
    }
}
