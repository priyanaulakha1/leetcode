class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        int k = 0;
        for(int i = 0; i < n; i++) {
            arr[k] = nums[i] * nums[i];
            k++;
        }
        Arrays.sort(arr);
        // for(int i = 0; i < n - 1; i++) {
        //     int swaps = 0;
        //     for(int j = 0; j < n - 1 - i; j++) {   // j++
        //         if(arr[j] > arr[j + 1]) {
        //             int temp = arr[j];
        //             arr[j] = arr[j + 1];
        //             arr[j + 1] = temp;
        //             swaps++;
        //         }
        //     }
        //     if(swaps == 0) {
        //         break;
        //     }
        // }

        return arr;
    }
}