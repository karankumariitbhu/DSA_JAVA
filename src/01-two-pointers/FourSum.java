package TwoPointers;

import java.util.*;

public class FourSum {
    // Brute force: check every quadruplet and use a set to remove duplicates.
    // Time: O(n^4) plus set costs, Space: O(number of unique quadruplets).
    public static List<List<Integer>> fourSumBrute(int[] nums, int target) {
        Set<List<Integer>> answer = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    for (int l = k + 1; l < nums.length; l++) {
                        long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];
                        if (sum == target) {
                            List<Integer> quad = Arrays.asList(nums[i], nums[j], nums[k], nums[l]);
                            Collections.sort(quad);
                            answer.add(quad);
                        }
                    }
                }
            }
        }
        return new ArrayList<>(answer);
    }

    // Optimal: sort, fix two values, then find the remaining pair with two pointers.
    // Time: O(n^3), Space: O(1) auxiliary, excluding the result.
    public static List<List<Integer>> fourSumOptimal(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> answer = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                int left = j + 1;
                int right = n - 1;

                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];

                    if (sum < target) left++;
                    else if (sum > target) right--;
                    else {
                        answer.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        left++;
                        right--;

                        while (left < right && nums[left] == nums[left - 1]) left++;
                        while (left < right && nums[right] == nums[right + 1]) right--;
                    }
                }
            }
        }
        return answer;
    }
}