class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxsum = nums[0];
        int minsum = nums[0];
        int ans = nums[0];
        for(int i=1;i<nums.length;i++){
            int v1= maxsum+nums[i];
            int v2 = minsum+nums[i];
            maxsum = (Math.max(nums[i],v1));
            minsum = (Math.min(nums[i],v2));
            ans = Math.abs(Math.max(Math.abs(ans),Math.max(Math.abs(maxsum),Math.abs(minsum))));
        }
        return Math.abs(ans);
    }
}