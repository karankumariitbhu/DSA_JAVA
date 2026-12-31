package TwoPointers;

import java.util.Arrays;

public class NextPermutation {
    // Brute force idea: generate every permutation, sort them lexicographically,
    // then select the permutation immediately after the current one.
    // Time: O(n! * n) or worse with sorting; Space: O(n! * n).
    // This method is intentionally represented as an explanation because generating
    // all permutations is impractical even for small arrays.

    // Optimal: find the first rising pair from the right, swap with the next larger
    // element on the right, then reverse the suffix.
    // Time: O(n), Space: O(1)
    public static void nextPermutation(int[] nums) {
        int i = nums.length - 2;

        // Find the pivot: first index where nums[i] < nums[i + 1].
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;

        if (i >= 0) {
            int j = nums.length - 1;

            // Rightmost element greater than the pivot is the smallest valid successor.
            while (nums[j] <= nums[i]) j--;

            swap(nums, i, j);
        }

        // Reverse the descending suffix to make it the smallest possible suffix.
        reverse(nums, i + 1, nums.length - 1);
    }

    private static void reverse(int[] a, int left, int right) {
        while (left < right) swap(a, left++, right--);
    }

    private static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}