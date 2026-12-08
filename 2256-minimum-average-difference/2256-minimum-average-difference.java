class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = nums[0];
        long ans = Integer.MAX_VALUE;
        int fans = 0;
        for (int i = 1; i < n; i++) {
            total += nums[i];
        }
            long t =0 ;
        for (int i = 0; i < nums.length; i++) {
            long x1 = (t+nums[i]) / (i + 1);
            long x2;
            if (n - i - 1 != 0)
                x2 = (total - nums[i]) / (n - i - 1);
            else
                x2 = 0;
            long diff = Math.abs(x1 - x2);
            if (diff < ans) {
                ans = diff;
                fans = i;
            }
            t=t+nums[i];
            total -= nums[i];
        }

        return fans;

    }
}