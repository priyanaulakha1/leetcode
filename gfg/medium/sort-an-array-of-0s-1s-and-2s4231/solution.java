class Solution {
    public void sort012(int[] arr) {
       int zeroes=0;
       int ones=0;
       int twos=0;
       for(int i=0;i<arr.length;i++){
           if(arr[i]==0) zeroes++;
           else if(arr[i]==1) ones++;
           else twos++;
       }
       for(int i=0;i<zeroes;i++){
           arr[i]=0;
       }
       for(int i=zeroes;i<zeroes+ones;i++){
           arr[i]=1;
       }
       for(int i=zeroes+ones;i<arr.length;i++){
           arr[i]=2;
       }
        
    }
}