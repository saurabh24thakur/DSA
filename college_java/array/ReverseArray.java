package college_java.array;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr={12,45,3,6,7,9,2};
        int[] fin_arr=reverse(arr);
        for(int i=0;i<fin_arr.length;i++){
            System.out.print(fin_arr[i]+" ");
        }
    }

    public static int[] reverse(int[] arr){
        int n =arr.length;
        for(int i=0;i<n/2;i++){
            swap(arr,i,n-i-1);
        }
        return arr;
    }

    public static void swap(int[] arr,int a,int b){
            int temp=arr[a];
            arr[a]=arr[b];
            arr[b]=temp;
    }
}
