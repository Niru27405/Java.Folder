import java.util.Scanner;

public class Basics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        

        int s = Math.addExact(a, b);
        System.out.println(s);

        if(a%2==0)
        {
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }

        if (a<b && c<b)
        {
            System.out.println("b is greater");
        }
        else if(b<c && a<c)
        {
            System.out.println("c is greater");
        }
        else
        {
            System.out.println("a is greater");
        }

        for(int i = 1;i<=n;i++)
        {
            System.out.print(i+" ");
            
        }
        System.out.println();
        int sum = 0;
        for (int i = 1;i<=n;i++)
        {
            sum += i;


        }
        System.out.print(sum);

    }
}
