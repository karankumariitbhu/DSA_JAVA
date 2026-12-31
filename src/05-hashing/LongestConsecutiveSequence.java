import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

    // BRUTE FORCE: For each value, repeatedly search the array for
    // the next consecutive value.
    // Time: O(n^3) with a linear contains check | Space: O(1).
    public static int bruteForce(int[] nums) {
        int longest = 0;

        for (int num : nums) {
            int current = num;
            int length = 1;

            while (contains(nums, current + 1)) {
                current++;
                length++;
            }

            longest = Math.max(longest, length);
        }
        return longest;
    }

    // Helper for the brute-force approach: linear search.
    private static boolean contains(int[] nums, int target) {
        for (int num : nums) {
            if (num == target) return true;
        }
        return false;
    }

    // OPTIMAL: Put all values in a HashSet.
    // Start counting only at sequence beginnings (num - 1 is absent).
    // Each value is visited a constant number of times on average.
    // Time: O(n) average | Space: O(n)
    public static int optimal(int[] nums) {
        Set<Integer> values = new HashSet<>();
        for (int num : nums) {
            values.add(num);
        }

        int longest = 0;

        for (int num : values) {
            // If the previous number exists, this is not the sequence start.
            if (!values.contains(num - 1)) {
                int current = num;
                int length = 1;

                while (values.contains(current + 1)) {
                    current++;
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }
        return longest;
    }
}
