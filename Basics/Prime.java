import java.util.Scanner;
public class Prime {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int Count = 0;

        for (int i=1;i<=Math.sqrt(n);i++)
        {
            if (n%i==0){
               Count += 1;
            }
            
        }
        if (Count == 2){
            System.out.println("Prime");
        }
        else{
            System.out.println("Not Prime");
        }
    }
}
