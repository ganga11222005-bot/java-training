package pattern;
public class namepattern {

    public static void main(String[] args) {

        for (int row = 0; row < 5; row++) {

            // G
            for (int col = 0; col < 5; col++) {

                if (row == 0 ||
                    row == 4 ||
                    col == 0 ||
                    (row == 2 && col >= 2) ||
                    (col == 4 && row >= 2))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.print("  ");

            // A
            for (int col = 0; col < 5; col++) {

                if ((row == 0 && col == 2) ||
                    (row == 2) ||
                    (col == 0 && row != 0) ||
                    (col == 4 && row != 0))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.print("  ");

            // N
            for (int col = 0; col < 5; col++) {

                if (col == 0 || col == 4 || row == col)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.print("  ");

            // G
            for (int col = 0; col < 5; col++) {

                if (row == 0 ||
                    row == 4 ||
                    col == 0 ||
                    (row == 2 && col >= 2) ||
                    (col == 4 && row >= 2))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.print("  ");

            // A
            for (int col = 0; col < 5; col++) {

                if ((row == 0 && col == 2) ||
                    (row == 2) ||
                    (col == 0 && row != 0) ||
                    (col == 4 && row != 0))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.println();
        }
    }
} 
    

