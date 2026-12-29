class Solution {
    public int findDuplicate(int[] nums) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            min=Math.min(min,nums[i]);
            max=Math.max(max,nums[i]);
            sum+=nums[i];
        }
        if(max==min) return max;
        int sum1=max*(max+1)/2;
        return sum-sum1;
    }
}