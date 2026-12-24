// class Solution {
//     public int findKthLargest(int[] nums, int k) {
//        PriorityQueue<Integer>
//         pq=new PriorityQueue<>();
//        for(int ele:nums){
//         pq.add(ele);
//         if(pq.size()>k) pq.remove();
//        }
//        return pq.peek();
//     }
// }
class Solution {
    public int findKthLargest(int[] nums, int k) {
        int n=nums.length;
        Arrays.sort(nums);
        return nums[n-k];
    }
}