package TwoPointers;

public class ContainerWithMostWater {
    // Brute force: calculate the area for every pair of vertical lines.
    // Time: O(n^2), Space: O(1)
    public static int maxAreaBrute(int[] height) {
        int maxArea = 0;

        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int width = j - i;
                int h = Math.min(height[i], height[j]);
                maxArea = Math.max(maxArea, width * h);
            }
        }
        return maxArea;
    }

    // Optimal: start at both ends. Move the shorter line because keeping it
    // cannot produce a taller container as the width gets smaller.
    // Time: O(n), Space: O(1)
    public static int maxAreaOptimal(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int width = right - left;
            int h = Math.min(height[left], height[right]);
            maxArea = Math.max(maxArea, width * h);

            if (height[left] < height[right]) left++;
            else right--;
        }
        return maxArea;
    }
}