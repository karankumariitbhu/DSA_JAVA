class Solution {
    public int Kmax(int[] arr) {
        int sum = 0;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            max = Math.max(max, sum);

            if (sum < 0) {
                sum = 0;
            }
        }
        return max;
    }

    public int Kmin(int[] arr) {
        int sum = 0;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            min = Math.min(min, sum);

            if (sum > 0) {
                sum = 0;
            }
        }
        return min;
    }

    public int TOTALSUM(int[] arr) {
        int totalsum = 0;

        for (int i = 0; i < arr.length; i++) {
            totalsum = totalsum + arr[i];
        }
        return totalsum;
    }

    public int maxSubarraySumCircular(int[] arr) {
        int total = TOTALSUM(arr);
        int maxsum = Kmax(arr);
        int minsum = Kmin(arr);
        int circularsum = total - minsum;

        if (maxsum < 0) {
            return maxsum;
        } else {
            return Math.max(maxsum, circularsum);
        }
    }
}
