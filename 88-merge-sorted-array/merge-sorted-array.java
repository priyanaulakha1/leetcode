// class Solution {
//     public void merge(int[] nums1, int m, int[] nums2, int n) {
//         int i = 0;
//         int j = 0;
//         int k = 0;
//         int[] arr = new int[m+n];
//         while(i < m && j < n){
//             if(nums1[i] < nums2[j]){
//                 arr[k] = nums1[i];
//                 i++;
//             }
//             else{
//                 arr[k] = nums2[j];
//                 j++;
//             }
//             k++;
//         }
//         while(i < m){
//             arr[k] = nums1[i];
//             i++;
//             k++;
//         }
//          while(j < n){
//             arr[k] = nums2[j];
//             j++;
//             k++;
//         }
//         for(int p=0;p<m+n;p++){
//             nums1[p]=arr[p];
//         }
//     }
// }


class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=m-1;int j=n-1;int k=m+n-1;
        while(i>=0 && j>=0){
            if(nums1[i]>nums2[j]){
                nums1[k]=nums1[i];
                i--;
            }
            else{
                nums1[k]=nums2[j];
                j--;
            }
            k--;
        }
        while(j>=0){
            nums1[k]=nums2[j];
            j--;
            k--;
        }
    }
}
