package BinarySearch;

public class MinDiff {
    static int minDiffElement(int[] arr, int target) {
        int n = arr.length;

        // Edge cases
        if (target <= arr[0]) return arr[0];
        if (target >= arr[n - 1]) return arr[n - 1];

        int low = 0, high = n - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) return arr[mid];

            if (target < arr[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        // At the end: arr[high] < target < arr[low]
        if ((target - arr[high]) <= (arr[low] - target)) {
            return arr[high];
        } else {
            return arr[low];
        }
    }

    public static void main(String[] args) {

        int[] arr={1, 3, 8, 10, 15};
        System.out.println(minDiffElement(arr,12));
    }

}
