import java.util.*;
public class Main {
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int start=1;
        int row=1;
        int space=n/2 ;
        

        while(row<=n){
            int i=1;
            while(i<=space){
                System.out.print("\t");
                i++;
            }
            int j=1;
            while(j<=2*row-1){
                System.out.print(start);
                start++;

            }
            if(row<n/2 +1){
                space--;
                j++;
                
            }else{
                space++;
                j--;
            }
            start=row;
            row++;
            System.out.println();
            
        }

    }
}