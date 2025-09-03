package college_java.pattern;

public class pattern9 {
    public static void main(String[] args) {
        int n = 5;        // total rows
        int space = n - 1; // spaces before first star
        int star = 1;      // stars in first row
        int row = 1;

        while (row <= n) {

            // print spaces
            int i = 1;
            while (i <= space) {
                System.out.print("  "); // double space for alignment
                i++;
            }

            // print stars
            int j = 1;
            while (j <= star) {
                System.out.print("* ");
                j++;
            }

            // move to next row
            System.out.println();

            // decrease spaces, increase stars
            space--;
            star += 2;
            row++;
        }
    }
}
