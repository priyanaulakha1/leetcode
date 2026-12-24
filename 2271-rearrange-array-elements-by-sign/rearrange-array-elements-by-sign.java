class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] positive=new int[nums.length/2];
        int[] negative=new int[nums.length/2];
        int k=0;int l=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0) positive[k++]=nums[i];
            else negative[l++]=nums[i];
        }
        int[] arr=new int[nums.length];
        int m=0;
        for(int i=0;i<positive.length;i++){
            arr[m++]=positive[i];
            arr[m++]=negative[i];
        } 
        return arr;

    }
}