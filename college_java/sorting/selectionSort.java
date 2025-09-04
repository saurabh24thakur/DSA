package college_java.sorting;

public class selectionSort {

    public static void main(String[] args) {
        int[] arr={4,-1,5,3,2,1};
        selectionSort sorter = new selectionSort();
        sorter.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public void sort(int[] arr){
        for(int i=0;i<arr.length;i++){
            int idx=min_idx(arr, i);
            int temp=arr[idx];
            arr[idx]=arr[i];
            arr[i]=temp;
        }
    }

    public static int min_idx(int[] arr, int idx){
        int mini=idx;
        for(int i=idx+1;i<arr.length;i++){
            if(arr[i] < arr[mini]){
                mini=i;
            }
        }
        return mini;
    }
}