package Functions;

import java.util.*;

public class Factoial {
    public static int calculateFactoial(int num) {
        int fact = 1;

        if (num < 0) {
            System.out.println("Invalid Number");
            return -1;
        }

        for (int i = 1; i <= num; i++) {
            fact *= i;
        }

        return fact;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int fact = calculateFactoial(n);

        System.out.println(n + "! = " + fact);
        sc.close();
    }
}
