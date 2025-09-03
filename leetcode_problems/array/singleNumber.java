package leetcode_problems.array;

class singleNumber {
    public static void main(String[] args) {
        int[] nums={3,3,4,5,6,4,5};
        System.out.println(find(nums));
    }
    public static int find(int[] nums) {
        int ans=0;
        for(int num:nums){
            ans=ans^num;
        }
        return ans;
        
    }
}

// ^ operator cancel out same element 
