public class FloorOfNumber{
    public static void main(String[] args) {
        int[] arr={2,3,5,9,14,16,18};
        int target=15;
        // System.out.println(BS(arr, target));
        int res=BS(arr ,target);
        if (res>=0){
                System.out.println(arr[res]);
        }

        
        
    }

//  Binary serach operation is done here  


    public static int BS( int[] nums , int tg){
        int start=0;
        int end=nums.length -1;
        boolean isAsc = nums[start] < nums[end];

        while (start<=end){
        int mid=start+ (end-start)/2;

            if (nums[mid]==tg){
                return mid;
            }

            if (isAsc){
                if (tg>nums[mid]){
                    start=mid+1;
                }
                else{
                    end=mid-1;
                }
            }
            else{
                if(tg>nums[mid]){
                    end=mid-1;
                }else{
                    start=mid+1;
                }
            }
        }
    return end; // return previous index of target value.............
         
    }
}
