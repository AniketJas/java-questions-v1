public class AlphabetA {
    public static void main(String args[]) {
        int n = 6;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 1 && j != 2) {
                    System.out.print("  ");
                } else if (i == 1 && j == 2) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
            for (int j = 1; j <= 3; j++) {
                if (i == 3 && j == 2) {
                    System.out.print("* ");
                } else if (j == 2) {
                    System.out.print("  ");
                } else {
                    System.out.print("* ");
                }
            }
            // System.out.println();
        }
    }
}
