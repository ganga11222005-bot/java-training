package pattern;
public class clgnamepattern {
    public static void main(String[] args) {

        for (int row = 0; row < 5; row++) {

            // P
            for (int col = 0; col < 5; col++) {

                if (col == 0 ||
                    (row == 0 && col < 4) ||
                    (row == 2 && col < 4) ||
                    (col == 4 && row > 0 && row < 2))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.print("  ");

            // E
            for (int col = 0; col < 5; col++) {

                if (col == 0 ||
                    row == 0 ||
                    row == 2 ||
                    row == 4)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.print("  ");

            // R
            for (int col = 0; col < 5; col++) {

                if (col == 0 ||
                    (row == 0 && col < 4) ||
                    (row == 2 && col < 4) ||
                    (col == 4 && row > 0 && row < 2) ||
                    (row == col && row >= 2))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.print("  ");

            // I
            for (int col = 0; col < 5; col++) {

                if (row == 0 ||
                    row == 4 ||
                    col == 2)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.println();
        }
    }
}
