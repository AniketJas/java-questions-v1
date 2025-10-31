import java.util.*;

public class SumOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int total = sumOdd(n);
        System.out.println("Sum of odd = " + total);
        sc.close();
    }

    static int sumOdd(int n) {
        int sum = 1;

        for (int i = 3; i <= n; i += 2) {
            sum += i;
        }
        return sum;
    }
}
