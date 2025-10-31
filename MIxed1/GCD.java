import java.util.*;

public class GCD {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("GCD = " + gcd(a, b));
        sc.close();
    }

    static int gcd(int a, int b) {

        int temp = (a < b) ? a : b;

        for (int i = temp - 1; i > 1; i--) {
            if (a % i == 0 && b % i == 0) {
                return i;
            }
        }
        return 1;
    }
}
