
/*
12345
1234
123
12
1
 */
import java.util.*;

public class InvNumPyr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        // Method-1
        for (int i = num; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Method-2
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= (num - i + 1); j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        sc.close();
    }
}
