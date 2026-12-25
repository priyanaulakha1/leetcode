class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]==nums[j]){
                    remove(nums,j,n);
                    n--;j--;
                }
            }
        }
        return n;
    }
    public static void remove(int[] nums,int j,int n){
        for(int i=j;i<n-1;i++){
            nums[i]=nums[i+1];
        }

       
    }
