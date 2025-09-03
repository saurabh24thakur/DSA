public class searchinrotatedsortedarray {

    public static void main(String[] args) {
        int[] arr = {3, 4, 5, 6, 7, 0, 1, 2};
        int target = 0;

        int pivot = findPivot(arr);
        int result;

        if (pivot == -1) {
            // Array is not rotated
            result = binarySearch(arr, 0, arr.length - 1, target);
        } else if (arr[pivot] == target) {
            result = pivot;
        } else if (target >= arr[0]) {
            result = binarySearch(arr, 0, pivot - 1, target);
        } else {
            result = binarySearch(arr, pivot + 1, arr.length - 1, target);
        }

        System.out.println( result);
    }

    // ✅ Binary Search
    public static int binarySearch(int[] arr, int start, int end, int target) {
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) start = mid + 1;
            else end = mid - 1;
        }
        return -1;
    }

    // ✅ Find Pivot (largest element)
    public static int findPivot(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }

            if (mid > start && arr[mid] < arr[mid - 1]) {
                return mid - 1;
            }

            if (arr[mid] <= arr[start]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return -1;
    }
}




// algorithm ? approach
// in this first of we find pivot elemnt bole to highest element by finding descending order of two consecutive  element 
// using if arr[mid]>arr[mid+1]  se
// if (arr[pivot] == target)
//  then pivot number hi targeted element h ise hi return krdo

// agar target elem bda ho start se then it means wo array ke starting part me h to array ke starting part me binary search lga diya
// and vice versa