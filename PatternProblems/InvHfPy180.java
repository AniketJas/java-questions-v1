
/*

    *
   **
  ***
 ****
*****

 */
import java.util.*;

public class InvHfPy180 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();

        // Method-1
        for (int i = 1; i <= row; i++) {
            for (int j = row; j > 0; j--) {
                if (j > i) {
                    System.out.print(" ");
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }

        // Method-2
        for (int i = 1; i <= row; i++) {
            // inner loop -> space print
            for (int j = 1; j <= (row - i); j++) {
                System.out.print(" ");
            }

            // inner loop -> star print
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        sc.close();
    }
}
