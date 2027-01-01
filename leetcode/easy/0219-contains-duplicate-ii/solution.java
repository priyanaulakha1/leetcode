 j < nums.length; j++) {
//                 if(nums[i] == nums[j]) {
//                     if(j-i <= k) return true;
//                 }
//             }
//         }
//         return false;
//     }
// }


class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (set.contains(nums[i])) {
                return true;
            }
            set.add(nums[i]);
            if (set.size() > k) {
                set.remove(nums[i-k]);
            }
        }

        return false;
    }
}