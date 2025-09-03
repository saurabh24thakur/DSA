package college_java.pattern;

public class pattern13 {
    public static void main(String[] args) {
        int n=5;
        int row=1;
        int star=1;
        while(row<=2*n-1 && row<=n){
            int i=1;
            while (i<=star ) { 
                System.out.print("* ");
                i++;
            }
            star++;
            row++;
            System.out.println(" ");

        }
        star=n-1;
        while(row<=2*n-1 && row>n){
            int i=1;
            while(i<=star){
                System.out.print("* ");
                i++;
            }
            star--;
            row++;
            System.out.println(" ");
        }
    }
}
