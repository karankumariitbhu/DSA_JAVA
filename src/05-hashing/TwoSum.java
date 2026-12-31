import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    // BRUTE FORCE: Try every pair and check whether its sum is target.
    // Time: O(n^2) | Space: O(1)
    // Returns the two indices, or an empty array if no pair exists.
    public static int[] bruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[0];
    }

    // OPTIMAL: For each number, look for its complement (target - num).
    // Store previously seen numbers and their indices in a HashMap.
    // Time: O(n) average | Space: O(n)
    public static int[] optimal(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }

            // Store the current number only after checking its complement,
            // so the same array element is not used twice.
            seen.put(nums[i], i);
        }
        return new int[0];
    }
}
