import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    // BRUTE FORCE: Compare every pair of elements.
    // Time: O(n^2) | Space: O(1)
    public static boolean bruteForce(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    // OPTIMAL: A HashSet stores only unique values.
    // If add() returns false, the value was already present.
    // Time: O(n) average | Space: O(n)
    public static boolean optimal(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }
}
