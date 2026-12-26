++){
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


