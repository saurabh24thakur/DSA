package college_java.pattern;

public class pattern19 {
    public static void main(String[] args) {
        int n = 7; // should be odd
        int star = n / 2;  // stars on each side
        int space = 1;     // spaces in the middle
        int row = 1;

        while (row <= n) {

            // left stars
            int i = 1;
            while (i <= star) {
                System.out.print("* ");
                i++;
            }

            // middle spaces
            int j = 1;
            while (j <= space) {
                System.out.print("  "); // two spaces for alignment
                j++;
            }

            // right stars
            int k = 1;
            while (k <= star) {
                
                System.out.print("* ");
                k++;
            }

            // adjust stars and spaces
            if (row < n / 2 + 1) {
                star--;
                space += 2;
            } else {
                star++;
                space -= 2;
            }

            // move to next line
            System.out.println();
            row++;
        }
    }
}
