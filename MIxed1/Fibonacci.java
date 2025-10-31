import java.util.*;

public class Fibonacci {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        System.out.print("Series = ");
        fibonacci(n);
        sc.close();
    }

    public static void fibonacci(int n) {
        int a = 0;
        int b = 1;
        int temp;

        for (int i = 1; i <= n; i++) {
            System.out.print(a + "  ");
            // System.out.print(b + " ");

            temp = a + b;
            a = b;
            b = temp;
        }
    }
}
