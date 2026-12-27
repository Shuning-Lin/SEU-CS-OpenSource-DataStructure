import java.util.Scanner;
import java.util.ArrayList;
class sell_ticket implements Runnable
{
    //题目里说是票号从0开始，但是示例是从1开始的，这里根据个人票号，采用示例说法:)
    public int tickets_now=1;
    public int tickets_max;
    sell_ticket(int tickets_max)
    {
        this.tickets_max=tickets_max;
    } 
    public synchronized void run()
    {
        while(this.tickets_now<=this.tickets_max)
        {
            System.out.println(Thread.currentThread().getName()+"正在出售火车票No."+tickets_now);
            tickets_now++;
            try
            {
                wait(10);
            }
            catch(InterruptedException e)
            {
                Thread.currentThread().interrupt();
                break;
            }
        }
        if(this.tickets_now>this.tickets_max)
            System.out.println(Thread.currentThread().getName()+"售罄");   
    }
}

public class Lab3
{
    public static void main(String[] args) throws InterruptedException
    {
        Scanner in = new Scanner(System.in);
        int n,m;
        System.out.println("请输入总票数:");n=in.nextInt();
        System.out.println("请输入站点数:");m=in.nextInt();
        
        sell_ticket sell = new sell_ticket(n);
        ArrayList<Thread> stations = new ArrayList<Thread>();
        for(int i=0;i<m;i++)
            stations.add(new Thread(sell,"售票点"+(i+1)));
 
        System.out.println("是否选择设置优先级:是(1) 否(0)");
        int flag;flag=in.nextInt();
        while(flag!=0 && flag!=1)
        {
            System.out.println("请正常输入0或1");
            flag=in.nextInt();
        }
        if(flag==1)
        {
            for(int i=0;i<m;i++)
            {
                System.out.println(stations.get(i).getName()+"的优先级为:");
                int priority = in.nextInt();
                stations.get(i).setPriority(priority);
            }
        }

        for(Thread station:stations)
        {
            station.start();
        }
        for(Thread station:stations)
            station.join();
        System.out.println("售票已结束");
    }
}
