import java.util.ArrayList;
import java.util.List;

public class MajorityElementII {

    // BRUTE FORCE: Count each distinct value and keep those appearing
    // more than n/3 times. The result can contain at most two values.
    // Time: O(n^2) | Space: O(1) auxiliary (excluding the result).
    public static List<Integer> bruteForce(int[] nums) {
        List<Integer> answer = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            // Skip a value already checked.
            boolean alreadyChecked = false;
            for (int value : answer) {
                if (value == nums[i]) {
                    alreadyChecked = true;
                    break;
                }
            }
            if (alreadyChecked) {
                continue;
            }

            int count = 0;
            for (int num : nums) {
                if (num == nums[i]) {
                    count++;
                }
            }

            if (count > nums.length / 3) {
                answer.add(nums[i]);
            }
        }
        return answer;
    }

    // OPTIMAL: Extended Boyer-Moore Voting Algorithm.
    // There can be at most two numbers occurring more than n/3 times.
    // Find two candidates, then verify their actual frequencies.
    // Time: O(n) | Space: O(1) auxiliary (excluding the result).
    public static List<Integer> optimal(int[] nums) {
        int candidate1 = 0;
        int candidate2 = 1;
        int count1 = 0;
        int count2 = 0;

        for (int num : nums) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            } else {
                // A different number cancels one vote from both candidates.
                count1--;
                count2--;
            }
        }

        // Candidates are not guaranteed to be valid: verify them.
        count1 = 0;
        count2 = 0;
        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
        }

        List<Integer> answer = new ArrayList<>();
        if (count1 > nums.length / 3) answer.add(candidate1);
        if (count2 > nums.length / 3) answer.add(candidate2);
        return answer;
    }
}
