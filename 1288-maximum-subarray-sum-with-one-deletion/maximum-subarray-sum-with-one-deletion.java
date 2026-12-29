class Solution {
    public int maximumSum(int[] arr) {
        int nodelete = arr[0];
        int onedelete = 0;
        int ans = arr[0];
        for(int i=1;i<arr.length;i++){
            int prev = nodelete;
             nodelete = Math.max(arr[i],prev+arr[i]);
            onedelete = Math.max(prev,onedelete+arr[i]);
            ans = Math.max(ans,Math.max(onedelete,nodelete));
        }
        return ans;
    }
}