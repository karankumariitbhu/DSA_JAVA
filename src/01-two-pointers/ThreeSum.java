package TwoPointers;

import java.util.*;

public class ThreeSum {
    // Brute force: examine every triplet and store unique sorted triplets.
    // Time: O(n^3) plus set costs, Space: O(number of unique triplets).
    public static List<List<Integer>> threeSumBrute(int[] nums) {
        Set<List<Integer>> answer = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if ((long) nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> triplet = Arrays.asList(nums[i], nums[j], nums[k]);
                        Collections.sort(triplet);
                        answer.add(triplet);
                    }
                }
            }
        }
        return new ArrayList<>(answer);
    }

    // Optimal: sort, fix one value, then use two pointers for the remaining pair.
    // Time: O(n^2), Space: O(1) auxiliary, excluding the result.
    public static List<List<Integer>> threeSumOptimal(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> answer = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue; // Skip duplicate first values.
            if (nums[i] > 0) break; // Remaining values cannot bring the sum back to zero.

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                long sum = (long) nums[i] + nums[left] + nums[right];

                if (sum < 0) left++;
                else if (sum > 0) right--;
                else {
                    answer.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;

                    while (left < right && nums[left] == nums[left - 1]) left++;
                    while (left < right && nums[right] == nums[right + 1]) right--;
                }
            }
        }
        return answer;
    }
}