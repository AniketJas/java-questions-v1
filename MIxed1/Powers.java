import java.util.*;

public class Powers {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int n = sc.nextInt();

        System.out.println(x + " to the power " + n + " = " + toPower(x, n));
        sc.close();
    }

    static long toPower(int x, int n) {
        long val = 1;
        for (int i = 1; i <= n; i++) {
            val *= x;
        }
        return val;
    }
}
