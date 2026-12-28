// class Solution {
//     public boolean isHappy(int n) {
//         int slow=n;int fast=n;
//         while(fast!=1){
//             slow=sumofsquareofdigits(slow);
//             fast=sumofsquareofdigits(sumofsquareofdigits(fast));
//             if(fast==1) return true;
//             if(slow==fast) return false;
//         }
//         return true;
//     }
//     public int sumofsquareofdigits(int n){
//         int sum=0;
//         while(n>0){
//         int digit=n%10;
//         sum=sum+(digit*digit);
//         n=n/10;
//         }
//         return sum;
//     }
// }




class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();
        while(n != 1 && !set.contains(n)) {
            set.add(n);
            int sum = 0;
            while(n > 0) {
                int digit = n % 10;
                sum += digit * digit;
                n = n / 10;
            }
            n = sum;
        }
        return n == 1;
    }
}
