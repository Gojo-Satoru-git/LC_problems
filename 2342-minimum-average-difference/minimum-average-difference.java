class Solution {
    public int minimumAverageDifference(int[] nums) {
        long prefixSum = 0;
        long suffixSum = 0;
        int n = nums.length;
        int res = 0;
        int minDiff = Integer.MAX_VALUE;
        for(int e:nums){
            suffixSum += e;
        }
        for(int i = 0 ; i < n ; ++i){
            prefixSum += nums[i];
            suffixSum -= nums[i];
            long avgDiff = Math.abs((prefixSum / (i + 1)) - (suffixSum / ((n-i-1) == 0 ? 1 : (n-i-1))));
            if(avgDiff < minDiff){
                res = i;
                minDiff = (int)avgDiff;
            }
        }
        return res;
    }
}