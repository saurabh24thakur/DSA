import java.util.Arrays;

public class CyclicSort {
    public static void main(String[] args) {
        int[] arr={3,2,1,5,4};
        cyclicsort(arr);
        System.out.println(Arrays.toString(arr));
        
        
    }

    public static void cyclicsort(int[] arr){
        int i=0;
        while(i<arr.length){
            int correctIndex=arr[i]-1;
            if(arr[correctIndex] != arr[i]){
                swap(arr,correctIndex,i);
            }else{
                i++;
            }
        }
    }

    public static void swap(int[] arr, int first , int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }
    
}
