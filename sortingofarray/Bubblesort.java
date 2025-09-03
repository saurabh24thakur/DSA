import java.util.Arrays;


public class Bubblesort {

     public static void main(String[] args) {
        int[] arr={3,5,4,1,2};
        System.out.println(Arrays.toString(bubbleSort(arr)));


     }
     public static int[] bubbleSort(int[] arr){

        for(int i=0;i<arr.length-1;i++){
            for(int j=1;j<arr.length-i;j++){
                if(arr[j]<arr[j-1]){
                    swap(arr,j);
                }
            }
        }
        return arr;

     }

     public static int[] swap(int[] arr, int m){
        int temp=arr[m];
        arr[m]=arr[m-1];
        arr[m-1]=temp;
        return arr;

     }

    
}