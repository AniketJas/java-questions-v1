import java.util.*;

public class CountNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int chk = 1, positive = 0, negative = 0, zeroes = 0, num;

        do {
            System.out.print("Enter a number : ");
            num = sc.nextInt();

            if (num > 0) {
                positive++;
            } else if (num < 0) {
                negative++;
            } else {
                zeroes++;
            }

            System.out.print("Want to enter more(0 for NO / 1 for YES) : ");
            chk = sc.nextInt();

            if (chk == 1) {
                continue;
            } else if (chk == 0) {
                break;
            } else {
                System.out.println("Invalid choice");
                break;
            }
        } while (chk == 1);

        System.out.println("+ve numbers = " + positive);
        System.out.println("Number of Zeroes = " + zeroes);
        System.out.println("-ve numbers = " + negative);

        sc.close();
    }
}
