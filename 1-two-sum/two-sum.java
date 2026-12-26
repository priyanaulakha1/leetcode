// class Solution {
//     public int[] twoSum(int[] nums, int target) {
//         int[] arr=new int[2];
//         int k=0;
//         for(int i=0;i<nums.length-1;i++){
//             for(int j=i+1;j<nums.length;j++){
//                 if(nums[i]+nums[j]==target){
//                     arr[0]=i;arr[1]=j;
//                 }
//             }
//         }
//         return arr;
//     }
// }

// class Solution {
//     public int[] twoSum(int[] nums, int target) {
//         int n=nums.length;
//         int[] arr=new int[2];
//         int k=0;
//         for(int i=0;i<n-1;i++){
//            for(int j=i+1;j<n;j++){
//             if(nums[i]+nums[j]==target){
//                 arr[k]=i;
//                 k++;
//                 arr[k]=j;
//             }
//            }
//         }
//         return arr; 
//     }
// }

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int rem=target-nums[i];
            if(map.containsKey(rem)){
                return new int[]{i,map.get(rem)};
            }
            map.put(nums[i],i);
        }
        return new int[]{};
    }
}


