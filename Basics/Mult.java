import java.util.Scanner;
public class Mult
{
    public static void main(String[] args)
    {
        Scanner a = new Scanner(System.in);
        int n = a.nextInt();

        for(int i=1 ; i<=10;i++)
        {
            System.out.println(n+"*"+i+"="+(n*i));
        }
    }
}
