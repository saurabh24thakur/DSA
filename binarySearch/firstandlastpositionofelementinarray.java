// 34......https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array

class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] ans = new int[2];        // Initialize result array
        ans[0] = search(nums, target, true);   // Find first occurrence
        ans[1] = search(nums, target, false);  // Find last occurrence
        return ans;
    }

    public int search(int[] nums, int target, boolean findFirst) {
        int start = 0, end = nums.length - 1;
        int ans = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] > target) {
                end = mid - 1;
            } else if (nums[mid] < target) {
                start = mid + 1;
            } else {
                ans = mid;
                if (findFirst) {
                    end = mid - 1;  // look on the left
                } else {
                    start = mid + 1;  // look on the right
                }
            }
        }

        return ans;
    }
}
