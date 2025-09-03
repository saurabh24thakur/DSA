package college_java.pattern;

public class pattern17 {
    public static void main(String[] args) {
        int n = 7;
        int star = n / 2; 
        int space = 1;    
        int row = 1;

        while (row <= n) {

            // left stars
            int i = 1;
            while (i <= star) {
                System.out.print("* ");
                i++;
            }

            // spaces
            int j = 1;
            while (j <= space) {
                System.out.print("  ");
                j++;
            }

            // right stars
            int k = 1;
            while (k <= star) {
                System.out.print("* ");
                k++;
            }

            // move to next row
            if (row < n / 2 + 1) {
                star--;
                space += 2;
            } else {
                star++;
                space -= 2;
            }

            row++;
            System.out.println();
        }
    }
}
