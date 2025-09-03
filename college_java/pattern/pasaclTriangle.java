
import java.util.*;

public class pasaclTriangle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int row = 0;
        int star=1;

        while (row < n) {
            int j = 0;
            int ncr=1;
            while (j < star) {
                System.out.print(ncr+" ");
                ncr=((row-j)*ncr)/(j+1);
                j++;
            }


            // next line ki prep
            row++;
            star++;
            System.out.println();
        }
    }
}
