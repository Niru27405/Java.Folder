import java.util.Scanner;

public class ReverseNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = 0;
        while(n!=0)
        {
            int lastd = n%10;
            r = r *10+lastd;
            n = n/10;

        }
        System.out.println(r);    }
}
