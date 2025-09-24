package array;

public class RemoveDuplicatesfromSortedArray {

    public static void main(String[] args) {
        
        int[] arr = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        removeDuplicates(arr);
        
    }

    public static void removeDuplicates(int[] arr) {
        int temp=arr[0];
        int lst=arr.length-1;
        for(int i=1;i<arr.length;i++){
            if(arr[i]!=temp){
                temp=arr[i];

            }else{
                arr
            }
        }

        

        
    }
}