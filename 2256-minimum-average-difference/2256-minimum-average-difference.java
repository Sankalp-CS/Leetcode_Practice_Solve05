class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        long[] suffix = new long[n];
        suffix[n - 1] = 0;
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i + 1];
        }
        long min = Long.MAX_VALUE;
        int minIndex = 0;
        for (int i = 0; i < n; i++) {
            long prefixAvg = prefix[i] / (i + 1);
            long suffixAvg=0;
            if (i != n - 1) {
              suffixAvg = suffix[i] / (n - i - 1);
            }
            long diff = Math.abs(prefixAvg - suffixAvg);
            if (min > diff) {
                min = diff;
                minIndex = i;
            }
        }
        return minIndex;
    }
}