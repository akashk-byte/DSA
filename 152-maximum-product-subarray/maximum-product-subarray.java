class Solution {
    public int maxProduct(int[] nums) {
        int ms = nums[0];
        int cs = nums[0];
        int res = nums[0];
        for(int i=1;i<nums.length;i++){
            int v1 = nums[i];
            int v2 = ms*nums[i];
            int v3  = cs*nums[i];
            ms = Math.max(v1,Math.max(v2,v3));
            cs = Math.min(v1,Math.min(v2,v3));   
            res = Math.max(res,Math.max(ms,cs));
        }
        return res;
    }
}