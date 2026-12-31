package TwoPointers;

public class TwoSumII {
    // Brute force: try every pair.
    // Time: O(n^2), Space: O(1)
    public static int[] twoSumBrute(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    return new int[]{i + 1, j + 1}; // LeetCode asks for 1-based indices.
                }
            }
        }
        return new int[0];
    }

    // Optimal: because the array is sorted, move the left or right pointer
    // according to whether the current sum is too small or too large.
    // Time: O(n), Space: O(1)
    public static int[] twoSumOptimal(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) return new int[]{left + 1, right + 1};
            if (sum < target) left++;
            else right--;
        }
        return new int[0];
    }
}