package college_java.Question;

import java.util.Scanner;

public class shoppingGame {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t>0){

            int m=sc.nextInt(); //aayush
        int n=sc.nextInt(); //harshit

        int a=0;
        int h=0;

        int phone=1;

        while(true){
            a=a+phone;
            if(a>m){
                System.out.println("Harshit");
                break;
            }
            phone++;
            h=h+phone;
            if(h>n){
                System.out.println("Aayush");
                break;
            }
            phone++;
        }
        t--;

        }
        
    }
    
}
