hSet<>();
//         for(int i=0;i<nums.length;i++){
//             if(set.contains(nums[i])) return nums[i];
//             else set.add(nums[i]);
//         }
//         return -1;
//     }
// }



// class Solution{
//     public int findDuplicate(int[] nums){
//         Arrays.sort(nums);
//         for(int i=0;i<nums.length-1;i++){
//             if(nums[i]==nums[i+1]) return nums[i];
//         }
//         return -1;
//     }
// }



class Solution{
    public int findDuplicate(int[] nums){
       int slow=0;int fast=0;
       do{
        slow=nums[slow];
        fast=nums[nums[fast]];
        if(slow==fast) break;
       }while(slow!=fast);

       int n1=0;int n2=slow;
       while(n1!=n2){
        n1=nums[n1];
        n2=nums[n2];
       }
       return n1;
    }
}