package college_java.pattern;

public class pattern3 {

    public static void main(String[] args) {
        int n = 5;
        int row = 1;
        int star = 5;

// row changing loop----------------------------------

        while (row <= n) {
            int i = 1;
// for printing star in each row-----------------------

            while (i <= star) {
                System.out.print("* ");
                i++;
                
            }
            star--;
            row++;
            System.out.println();

        }

    }
}

// * * * * *
// * * * *
// * * *
// * *
// *
