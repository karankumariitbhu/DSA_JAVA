package TwoPointers;

import java.util.Arrays;

public class MergeSortedArrays {
    // Brute force: copy both arrays into one array, sort it, then copy back to nums1.
    // Time: O((m+n) log(m+n)), Space: O(m+n)
    public static void mergeBrute(int[] nums1, int m, int[] nums2, int n) {
        int[] combined = new int[m + n];

        System.arraycopy(nums1, 0, combined, 0, m);
        System.arraycopy(nums2, 0, combined, m, n);
        Arrays.sort(combined);
        System.arraycopy(combined, 0, nums1, 0, m + n);
    }

    // Optimal: fill nums1 from the back so its original values are not overwritten.
    // Time: O(m+n), Space: O(1)
    public static void mergeOptimal(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
    }
}