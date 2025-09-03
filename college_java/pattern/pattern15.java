package college_java.pattern;

public class pattern15 {

    public static void main(String[] args) {

        int n = 5;
        int star = n;
        int row = 1;
        int space = 0;

        while (row < 2 * n - 1) {
            int i = 1;
            int j = 1;
            while (i <= space) {
                System.out.print("  ");
                i++;
            }
            while (j <= star) {
                System.out.print("* ");
                j++;
            }
            if (row <= n) {
                space++;
                star--;
            } else {
                space--;
                star++;
            }
            System.out.println(" ");
        }

    }
}
