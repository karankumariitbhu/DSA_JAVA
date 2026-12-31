package TwoPointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class NextPermutation {
    // Brute force: generate all permutations, sort them lexicographically,
    // and choose the one immediately after the input permutation.
    // Time: factorial; Space: factorial. This is only for learning, not large inputs.
    public static void nextPermutationBrute(int[] nums) {
        List<int[]> all = new ArrayList<>();
        generate(nums.clone(), 0, all);

        all.sort((a, b) -> {
            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i]) return Integer.compare(a[i], b[i]);
            }
            return 0;
        });

        int current = -1;
        for (int i = 0; i < all.size(); i++) {
            if (Arrays.equals(all.get(i), nums)) {
                current = i;
                break;
            }
        }

        // If input is the last permutation, wrap around to the first.
        int[] next = all.get((current + 1) % all.size());
        System.arraycopy(next, 0, nums, 0, nums.length);
    }

    private static void generate(int[] nums, int index, List<int[]> all) {
        if (index == nums.length) {
            all.add(nums.clone());
            return;
        }
        Set<Integer> usedAtThisPosition = new HashSet<>();

        for (int i = index; i < nums.length; i++) {
            // Avoid generating the same permutation more than once when values repeat.
            if (!usedAtThisPosition.add(nums[i])) continue;

            swap(nums, index, i);
            generate(nums, index + 1, all);
            swap(nums, index, i); // Backtrack: restore the array.
        }
    }

    // Optimal: find the first rising pair from the right, swap with the next larger
    // element on the right, then reverse the suffix.
    // Time: O(n), Space: O(1)
    public static void nextPermutationOptimal(int[] nums) {
        int i = nums.length - 2;

        // Find the pivot: first index where nums[i] < nums[i + 1].
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;

        if (i >= 0) {
            int j = nums.length - 1;
            // Rightmost element greater than pivot is its smallest valid successor.
            while (nums[j] <= nums[i]) j--;
            swap(nums, i, j);
        }

        // Reverse descending suffix to make it the smallest possible suffix.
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