import java.util.HashMap;
import java.util.Map;

public class MajorityElementI {

    // BRUTE FORCE: For every element, count how many times it appears.
    // Time: O(n^2) | Space: O(1)
    public static int bruteForce(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int count = 0;

            for (int j = 0; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                }
            }

            if (count > nums.length / 2) {
                return nums[i];
            }
        }
        return -1; // No majority element.
    }

    // BETTER: Store each number's frequency in a HashMap.
    // Time: O(n) average | Space: O(n)
    public static int better(int[] nums) {
        Map<Integer, Integer> frequency = new HashMap<>();

        for (int num : nums) {
            int count = frequency.getOrDefault(num, 0) + 1;
            frequency.put(num, count);

            if (count > nums.length / 2) {
                return num;
            }
        }
        return -1;
    }

    // OPTIMAL: Boyer-Moore Voting Algorithm.
    // First find a candidate; then verify it because this version does not
    // assume that a majority element is guaranteed to exist.
    // Time: O(n) | Space: O(1)
    public static int optimal(int[] nums) {
        int candidate = 0;
        int votes = 0;

        for (int num : nums) {
            if (votes == 0) {
                candidate = num;
            }

            votes += (num == candidate) ? 1 : -1;
        }

        int count = 0;
        for (int num : nums) {
            if (num == candidate) {
                count++;
            }
        }

        return count > nums.length / 2 ? candidate : -1;
    }
}
