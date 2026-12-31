package TwoPointers;

public class TrappingRainWater {
    // Brute force: for each index, find the tallest bar on its left and right.
    // Water at i = min(leftMax, rightMax) - height[i].
    // Time: O(n^2), Space: O(1)
    public static int trapBrute(int[] height) {
        int water = 0;

        for (int i = 0; i < height.length; i++) {
            int leftMax = 0;
            int rightMax = 0;

            for (int left = 0; left <= i; left++) {
                leftMax = Math.max(leftMax, height[left]);
            }
            for (int right = i; right < height.length; right++) {
                rightMax = Math.max(rightMax, height[right]);
            }

            water += Math.max(0, Math.min(leftMax, rightMax) - height[i]);
        }
        return water;
    }

    // Optimal: process the side with the smaller current boundary.
    // Its opposite boundary is at least as high as the larger current boundary,
    // so the smaller side's max determines the trapped water.
    // Time: O(n), Space: O(1)
    public static int trapOptimal(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] <= height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }
        return water;
    }
}