import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {

    // BRUTE FORCE: Build groups by comparing each word's sorted form
    // with the sorted form of the first word in each existing group.
    // Time: O(n^2 * k log k) | Space: O(n * k), where k is word length.
    public static List<List<String>> bruteForce(String[] words) {
        List<List<String>> groups = new ArrayList<>();
        List<String> groupKeys = new ArrayList<>();

        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            int matchingGroup = -1;
            for (int i = 0; i < groupKeys.size(); i++) {
                if (groupKeys.get(i).equals(key)) {
                    matchingGroup = i;
                    break;
                }
            }

            if (matchingGroup == -1) {
                groupKeys.add(key);
                groups.add(new ArrayList<>());
                matchingGroup = groups.size() - 1;
            }

            groups.get(matchingGroup).add(word);
        }
        return groups;
    }

    // OPTIMAL average-time approach: Use a frequency signature as the key.
    // Words with the same 26-letter frequency belong to the same group.
    // Assumes all words contain lowercase English letters.
    // Time: O(n * k) | Space: O(n * k), where k is word length.
    public static List<List<String>> optimal(String[] words) {
        Map<String, List<String>> groups = new HashMap<>();

        for (String word : words) {
            int[] frequency = new int[26];

            for (int i = 0; i < word.length(); i++) {
                frequency[word.charAt(i) - 'a']++;
            }

            // Delimit counts so different frequency arrays cannot form
            // an ambiguous key (for example, [1, 11] vs [11, 1]).
            StringBuilder keyBuilder = new StringBuilder();
            for (int count : frequency) {
                keyBuilder.append('#').append(count);
            }
            String key = keyBuilder.toString();

            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }
}
