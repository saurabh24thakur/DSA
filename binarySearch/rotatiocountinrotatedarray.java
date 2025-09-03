// question ---  count the no of rotation in a rotated array

public class rotatiocountinrotatedarray {
    public static void main(String[] args) {
        int[] arr={4,5,6,7,8,0,1,2,3};
        System.out.println(findpivot(arr)+1);
        
    }

    public static int findpivot(int[] arr){
        int start=0;
        int end=arr.length-1;

        while(start<=end){
            int mid=start+(end-start)/2;
            if(mid<end && arr[mid]>arr[mid+1]){
                return mid;
            }
            if(mid>start && arr[mid]<arr[mid-1]){
                return mid-1;
            }

            if(arr[mid]>arr[start]){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
    return -1;
    }
    
}

// approach
// let arr={4,5,6,7,0,1,2,3}
// we can clearly notice that this array is rotated pivot +1 times
