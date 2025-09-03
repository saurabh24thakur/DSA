package college_java.lecture4;

public class binary {

    public static void main(String[] args) {
        int n = 10;
        int bin_num = 0;
        int i = 1;
        while (n > 0) {
            int rem = n % 2;
            bin_num = bin_num + rem * i;
            i=i*10;

            n = n / 2;

        }
        System.out.println(bin_num);
    }

}
