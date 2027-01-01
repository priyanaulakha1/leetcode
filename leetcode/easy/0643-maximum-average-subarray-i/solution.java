th.max(maxavg, avg);
//         }

//         return maxavg;
//     }
// }



class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double maxavg = Double.NEGATIVE_INFINITY;
        for(int i = 0; i <= n-k; i++){
            double sum = 0;
            for(int j = i; j < i+k; j++){
                sum += nums[j];
            }
            double avg = sum/k;
            maxavg = Math.max(avg, maxavg);
        }
        return maxavg;
    }
}
