import java.util.Arrays;

public class ValidAnagram {

    // BRUTE FORCE: Sort both character arrays and compare them.
    // Time: O(n log n) | Space: O(n) for the character arrays.
    public static boolean bruteForce(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        char[] first = s.toCharArray();
        char[] second = t.toCharArray();

        Arrays.sort(first);
        Arrays.sort(second);

        return Arrays.equals(first, second);
    }

    // OPTIMAL for lowercase English letters: Count each character.
    // Every character must have the same frequency in both strings.
    // Time: O(n) | Space: O(1), because the array always has 26 slots.
    public static boolean optimal(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] frequency = new int[26];

        for (int i = 0; i < s.length(); i++) {
            frequency[s.charAt(i) - 'a']++;
            frequency[t.charAt(i) - 'a']--;
        }

        for (int count : frequency) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
}
