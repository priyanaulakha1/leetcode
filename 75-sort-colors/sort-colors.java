// class Solution {
//     public void sortColors(int[] nums) {
//         int red=0;int white=0;int blue=0;
//         for(int i=0;i<nums.length;i++){
//             if(nums[i]==0) red++;
//             else if(nums[i]==1) white++;
//             else blue++;
//         }
//         for(int i=0;i<red;i++){
//             nums[i]=0;
//         }
//         for(int i=red;i<red+white;i++){
//             nums[i]=1;
//         }
//         for(int i=red+white;i<nums.length;i++){
//             nums[i]=2;
//         }
//     }
// }

//  using two pointers
class Solution{
    public void sortColors(int[] nums){
        int i=0;int k=0;int j=nums.length-1;
        while(k<=j){
            if(nums[k]==1){
                k++;
            }
            else if( nums[k]==2){
                int temp=nums[k];
                nums[k]=nums[j];
                nums[j]=temp;
                j--;
                // we didnt increse k because we dont know after swapping whwther at k it is 0 0r 1;
            }
            else {
                int temp=nums[k];
                nums[k]=nums[i];
                nums[i]=temp;
                i++;k++;
                // if nums[k]==0;

            }
        }

    }
}
