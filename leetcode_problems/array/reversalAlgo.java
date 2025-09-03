package leetcode_problems.array;

public class reversalAlgo {
    public static void main(String[] args) {

       Rotate(nums,k);
        
    }


    public void Rotate(int[] nums, int k){
        int n=nums.length;
       k=k%n;

    //    starting ke n-k elem ke liye
       revrse(nums,0,n-k-1);

    //    last ke elem kle liye
    reverse(arr,n-k,n-1);
    // all element reversed
    reverse(arr,0,n-1);
    //    for(int j=1;j<=k;j++){
    //        int item=nums[n-1];
    //        for(int i=n-2;i>=0;i--){
    //            nums[i+1]=nums[i];
    //        }
    //        nums[0]=item;
    //    }

   }

   public static void reverse(int[] nums, int i,int j){
    while(i<j){
        int temp=nums[i];
        
    }
   }

    
}


