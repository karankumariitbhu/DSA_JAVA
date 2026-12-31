package TwoPointers;

public class ValidPalindrome {
    // Brute force: build a cleaned string, reverse it, and compare.
    // Time: O(n), Space: O(n)
    public static boolean isPalindromeBrute(String s) {
        StringBuilder clean = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                clean.append(Character.toLowerCase(ch));
            }
        }

        String reversed = clean.reverse().toString();
        return clean.toString().equals(reversed);
    }

    // Optimal: compare valid characters from both ends without building a new string.
    // Time: O(n), Space: O(1)
    public static boolean isPalindromeOptimal(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;

            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}