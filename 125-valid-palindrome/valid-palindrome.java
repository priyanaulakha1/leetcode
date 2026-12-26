// class Solution {
//     public boolean isPalindrome(String s) {
//         StringBuilder str=new StringBuilder();
//         for(int i=0;i<s.length();i++){
//             if(Character.isLetterOrDigit(s.charAt(i))) str.append(s.charAt(i));
//         }
//         String str1=str.toString().toLowerCase();
//         int i=0;int j=str1.length()-1;
//         while(i<=j){
//             if(str1.charAt(i)!=str1.charAt(j)){
//                 return false;
//             }
//             i++;j--;
//         }
//         return true;
//     }
// }
class Solution {
    public boolean isPalindrome(String s) {
        int i=0;
        int j=s.length()-1;

        while(i<j) {
            if(!Character.isLetterOrDigit(s.charAt(i))) {
                i++;
                continue;
            }
            if(!Character.isLetterOrDigit(s.charAt(j))) {
                j--;
                continue;
            }
            if(Character.toLowerCase(s.charAt(i)) != 
               Character.toLowerCase(s.charAt(j))) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}