import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

/**
 * 管理 {@code scores.obj} 中的学生成绩。整张表保存为一个二维字符串数组，
 * 每一行依次存放一名学生的学号、姓名和成绩。
 */
public class Ex2
{
    private final File path = new File("scores.obj");

    /**
     * 从文件中读回整张成绩表。
     * @return 按保存顺序排列的学生记录
     * @throws Exception 文件无法读取或其中的对象无法还原为成绩表时抛出
     */
    public String[][] read_to_memory() throws Exception
    {
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(this.path)))
        {
            Object data = in.readObject();
            String[][] record = (String[][]) data;
            return record;
        }
        catch(Exception e)
        {
            throw e;
        }
    }

    /**
     * 用完整的成绩表覆盖原文件，而不是在文件末尾追加单条记录。
     * @param scores 要保存的全部学生记录
     */
    public void write_to_file(String[][] scores)
    {
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path)))
        {
            out.writeObject(scores);
        }
        catch(Exception e)
        {
            System.err.println("写入文件失败");
        }
    }

    private static void print_records(String[][] scores)
    {
        for(String[] row : scores)
            System.out.printf("%s\t%s\t%s%n", row[0], row[1], row[2]);
    }

    private static String[][] add_students(String[][] scores, Scanner in)
    {
        System.out.println("请输入要添加的数量:");
        int newStudentCount = in.nextInt();
        int old_count = scores.length;
        // 保留已有记录，为新学生留出位置；第一条新记录的下标是 old_count。
        String[][] updatedScores = Arrays.copyOf(scores, old_count + newStudentCount);

        System.out.println("请依次输入每名学生的学号、姓名和成绩:");
        for(int row = old_count; row < updatedScores.length; row++)
        {
            String id = in.next();
            String name = in.next();
            String grade = in.next();
            String[] student = {id, name, grade};
            updatedScores[row] = student;
        }
        return updatedScores;
    }

    private void run()
    {
        try
        {
            Scanner in = new Scanner(System.in);
            String[][] scores = read_to_memory();
            System.out.println("当前文件中的内容为:");
            print_records(scores);

            String[][] updatedScores = add_students(scores, in);
            write_to_file(updatedScores);
            System.out.println("添加后文件中的内容为:");
            // 显示从文件重新读取的记录，而不是直接打印内存中的 updatedScores。
            String[][] savedScores = read_to_memory();
            print_records(savedScores);
        }
        catch(Exception e)
        {
            System.err.println("读取文件失败");
        }
    }

    public static void main(String[] args)
    {
        Ex2 instance = new Ex2();
        instance.run();
    }
}
