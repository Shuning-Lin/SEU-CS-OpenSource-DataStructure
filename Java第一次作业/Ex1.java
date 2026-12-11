import java.util.Scanner;
import java.util.ArrayList;
import java.util.regex.Pattern;
import java.util.Collections;
import java.util.Comparator;
import java.io.*;

/**
 * 递归查找指定目录中后缀匹配的文件，按最后修改时间排序，并保存和打印文件路径。
 */
public class Ex1
{
    private File file_name;
    private String suffix;
    private int ascending;
    private String regex;
    private ArrayList<File> files;

    /**
     * 读取查找条件，并创建空的结果列表。
     *
     * @param in 用于读取查找条件的扫描器
     */
    public Ex1(Scanner in)
    {
        this.input(in);
        this.files = new ArrayList<File>();
    }

    /**
     * 依次读取目录路径、不带点的后缀和排序方向，并生成用于筛选文件名的正则表达式。
     *
     * @param in 提供以上三项输入的扫描器
     */
    public void input(Scanner in)
    {
        System.out.println("请输入目录名:");
        this.file_name = new File(in.nextLine());
        System.out.println("请输入后缀名:");
        this.suffix = in.nextLine();
        System.out.println("升序(1)or降序(0):");
        this.ascending = in.nextInt();
        this.regex = ".*"+Pattern.quote("."+this.suffix);
    }

    /**
     * 将后缀匹配的文件追加到结果列表。遇到目录时递归检查其内容，无法列出的目录会被跳过。
     *
     * @param file_name 当前要检查的文件或目录
     */
    public void find_target_by_recursion(File file_name)
    {
        if(file_name.isFile() && file_name.getName().matches(this.regex))
            files.add(file_name);

        if(file_name.isDirectory())
        {
            File[] temp = file_name.listFiles();
            if(temp == null)
                return;
            for(File file:temp)
                find_target_by_recursion(file);
        }
    }
    
    /**
     * 按文件的最后修改时间对结果列表就地排序：升序时较旧的文件在前，降序时较新的文件在前。
     */
    public void sort()
    {
        Comparator<File> by_time = new Comparator<File>()
        {
            public int compare(File a, File b)
            {
                if(ascending == 1)
                    return Long.compare(a.lastModified(),b.lastModified());
                return Long.compare(b.lastModified(),a.lastModified());
            }
        };
        Collections.sort(files,by_time);
    }

    /**
     * 将文件路径按列表顺序逐行写入 {@code result.txt}，并打印到控制台。
     * 已有的结果文件会被覆盖；写入失败时，错误信息输出到标准错误流。
     */
    public void save_and_print()
    {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("result.txt")))
        { 
            for(File file:this.files)
            {
                writer.write(file.toString());
                writer.newLine();
                System.out.println(file.toString());    
            }
        }
        catch(IOException e)
        {
            System.err.println("写入文件失败"+e.getMessage());
        }
    }

    /**
     * 从起始目录查找匹配文件，按修改时间排序，再保存并打印结果。
     */
    public void run()
    {
        this.find_target_by_recursion(this.file_name);
        this.sort();
        this.save_and_print();
    }

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in); 
        Ex1 instance = new Ex1(in);
        instance.run();
    }
}