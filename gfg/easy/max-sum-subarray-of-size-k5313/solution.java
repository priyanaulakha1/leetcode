class Solution {
    public int maxSubarraySum(int[] nums, int k) {
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        int res=sum;
        for(int i=k;i<nums.length;i++){
        sum=sum-nums[i-k];
        sum=sum+nums[i];
        res=Math.max(res,sum);
        }
        return res;
        
    }
}