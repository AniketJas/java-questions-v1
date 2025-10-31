import java.util.*;

public class Grades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int chk = 1;
        int marks = 0;

        do {
            System.out.print("Enter the marks = ");
            int temp = sc.nextInt();
            marks += temp;
            System.out.print("Do you want to enter more(only 0-No and 1-Yes allowed) ?? ");
            chk = sc.nextInt();
        } while (chk == 1);

        if (marks >= 90) {
            System.out.println("This is good");
        } else if (marks <= 89 && marks >= 60) {
            System.out.println("This is also good");
        } else {
            System.out.println("This is good as well");
        }
        sc.close();
    }
}
