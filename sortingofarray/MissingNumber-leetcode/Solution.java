//question no 268

class Solution {
    public int missingNumber(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            int correctIndex = nums[i];
            if (nums[i] < nums.length && nums[correctIndex] != nums[i]) {
                swap(nums, correctIndex, i);
            } else {
                i++;
            }
        }

        for (int index = 0; index < nums.length; index++) {
            if (nums[index] != index) {
                return index;
            }
        }

        return nums.length;
    }

    public static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}


/*
 * let resolve the question using cyclic sort
 * two cases 
 * 1st--
 * when N is present in arr={4,2,1,0}
 * index doesnt match is the answer
 * 
 *2nd--
 when n is not present in arr={0,3,2,1} 
 *   n is the answer
 */