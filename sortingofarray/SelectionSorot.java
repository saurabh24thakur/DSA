import java.util.Arrays;

public class SelectionSorot {

    public static void main(String[] args) {
        int[] arr = { 3, 5, 4, 1, 2 };
        System.out.println(Arrays.toString(selectionSort(arr)));

    }


    public static int[] swap(int[] arr, int m,int n) {
        int temp = arr[m];
        arr[m] = arr[n];
        arr[n] = temp;
        return arr;

    }

    public static int[] selectionSort(int[] arr) {
        for(int i=0;i<arr.length-1;i++){
            int last = arr.length-1-i;
            int maxIndex=getMaxIndex(arr,0,last);
            swap(arr,maxIndex,last);
        }
        return arr;
    }

    public static int getMaxIndex(int[] arr,int start,int last){
        int max=start;
        for(int i=0;i<=last;i++){
            if(arr[max]<arr[i]){
                max=i;
            }
        }
        return max;

    }
           

}
