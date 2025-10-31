package Functions;

import java.util.*;

public class Prime {
    public static int checkPrime(int n) {
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return 0;
            }
        }
        return 1;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int chk = checkPrime(n);

        if (chk == 0) {
            System.out.println("Not Prime");
        } else {
            System.out.println("Prime Number");
        }

        sc.close();
    }
}
