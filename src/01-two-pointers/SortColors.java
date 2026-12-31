package TwoPointers;

import java.util.Arrays;

public class SortColors {
    // Brute force: use a comparison sort.
    // Time: O(n log n), Space: depends on the sorting implementation.
    public static void sortColorsBrute(int[] nums) {
        Arrays.sort(nums);
    }

    // Optimal: Dutch National Flag algorithm.
    // 0..low-1 are zeros, low..mid-1 are ones, high+1..end are twos.
    // Time: O(n), Space: O(1)
    public static void sortColorsOptimal(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else { // nums[mid] == 2
                swap(nums, mid, high);
                high--; // Do not move mid yet; the swapped-in value is unprocessed.
            }
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}