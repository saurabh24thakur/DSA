package college_java.sorting;

public class selectionSort {

   public static void main(String[] args) {
        int[] arr={3,2,4,5,6,7};
        selectionSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }

   }

   public static void selectionSort(int[] arr){
        for (int i = 0; i < arr.length-1; i++) {
            int minidx=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[minidx]){
                    minidx=j;
                }
            }
            swap(arr,i,minidx);


            
        }

   }


   public static void swap(int[] arr,int a, int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
   }
}