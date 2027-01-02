// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//         HashMap<Character,Integer> map = new HashMap<>();
//         int st = 0;
//         int length = 0;
//         for(int i = 0; i < s.length(); i++) {
//             if(map.containsKey(s.charAt(i))) {
//                 st = Math.max(st, map.get(s.charAt(i)) + 1);
//             }
//             map.put(s.charAt(i), i);
//             length = Math.max(length, i - st + 1);
//         }
//         return length;
//     }
// }

// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//         int length = 0;
//         for(int i = 0; i < s.length(); i++) {
//             Set<Character> set = new HashSet<>();
//             for(int j = i; j < s.length(); j++) {
//                 if(set.contains(s.charAt(j))) {
//                     break;
//                 }
//                 set.add(s.charAt(j));
//                 length = Math.max(length, j-i+1);
//             }
//         }

//         return length;
//     }
// }


class Solution{
    public int lengthOfLongestSubstring(String s){
        int length=0;
        Set<Character> set=new HashSet<>();
        int i=0;
        int j=0;
        while(j<s.length()){
            while(set.contains(s.charAt(j))){
                set.remove(s.charAt(i));
                i++;
            }
            set.add(s.charAt(j));
            length=Math.max(length,j-i+1);
            j++;
        }
        return length;
    }
}