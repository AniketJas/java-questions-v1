package Functions;

import java.util.*;

public class OddEven {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        checkEven(n);
        sc.close();
    }

    static void checkEven(int n) {
        if (n % 2 == 0) {
            System.out.println("Even");
            return;
        }
        System.out.println("Odd");
    }
}
