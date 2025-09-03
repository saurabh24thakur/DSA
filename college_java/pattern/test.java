
public class test {

    public static void main(String args[]) {
        int n = 4;
        
        int i = 0;
        int row = 1;
        while (row <= n) {
            int j = 1;
            while (j <= row) {
                System.out.print(fabonicci(i) + "  ");
                i++;
                j++;
            }
            System.out.println();
            row++;
        }

    }

    public static int fabonicci(int n) {
        if (n == 1) {
            return 1;
        }
        if (n == 0) {
            return 0;
        }

        return fabonicci(n - 1) + fabonicci(n - 2);
    }
}
