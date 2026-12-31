import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {

    // BRUTE FORCE: Count frequencies, then sort distinct numbers by
    // frequency in descending order.
    // Time: O(n + m log m) | Space: O(m), where m is distinct values.
    public static int[] bruteForce(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        List<Integer> values = new ArrayList<>(frequency.keySet());
        values.sort((a, b) -> frequency.get(b) - frequency.get(a));

        int size = Math.min(k, values.size());
        int[] answer = new int[size];
        for (int i = 0; i < size; i++) {
            answer[i] = values.get(i);
        }
        return answer;
    }

    // OPTIMAL: Bucket sort. A value can occur at most nums.length times,
    // so use its frequency as an index into the bucket array.
    // Time: O(n) | Space: O(n)
    public static int[] optimal(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        // buckets[f] contains all values that appear exactly f times.
        List<Integer>[] buckets = new List[nums.length + 1];

        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            int count = entry.getValue();
            if (buckets[count] == null) {
                buckets[count] = new ArrayList<>();
            }
            buckets[count].add(entry.getKey());
        }

        int[] answer = new int[Math.min(k, frequency.size())];
        int index = 0;

        // Read buckets from highest frequency to lowest.
        for (int count = buckets.length - 1; count >= 1 && index < answer.length; count--) {
            if (buckets[count] == null) continue;

            for (int value : buckets[count]) {
                answer[index++] = value;
                if (index == answer.length) break;
            }
        }
        return answer;
    }
}
