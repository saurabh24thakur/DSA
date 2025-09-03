package college_java.pattern;

public class pattern14 {

    


   public static void main(String[] args) {
    int n = 5;
    int star = 1;
    int space = n - 1;
    int row = 1;
    while(row<=2*n-1 ){
        int i=1;
        int j=0;
        while(j<space){
            System.out.print("  ");
            j++;
        }
        while(i<=star){
            
        System.out.print("* ");
        i++;
        }
        row++;
        if(row<=n){
        star++;
        space--;


        }else{
            star--;
        space++;

        }
        System.out.println(" ");
    }
   }
}
