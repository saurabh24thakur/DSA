package college_java.array;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr={10,3,4,6,7,9};
        int item=6;
        System.out.print(ls(arr,item));
        
    }

    public static int ls(int[] arr,int item){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==item){
                return i;
            }
        }
        return -1;

    }
    
}
