// find the position of element of infinite array
//   you have to assume you dont know lentghof array cant use length method
//  Amazon interview question.....

public class findthepositionofelementininfinitearray {
    public static void main(String[] args) {
        int[] arr = {3, 4, 5, 6, 7, 8, 9}; // Assume infinite array
        int target = 6;

        int result = searchrange(arr, target);
        System.out.println( result);
    }

    public static int searchrange(int[] arr, int target){
        int start=0;
        int end=1;
        while(arr[end] < target){
            int newstart=end;
            end=end+(end-start+1)*2;
            start=newstart;
        }
        return search(arr,target,start,end);
    }

    public static int search(int[] arr, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > target) {
                end = mid - 1;
            } else if (arr[mid] < target) {
                
                start = mid + 1;
            } else {
                return mid;
            }

        }
        return -1;
    }
    
}
