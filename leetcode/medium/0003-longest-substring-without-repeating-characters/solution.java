class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        int length=0;
        for(int i=0;i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                length=Math.max(length,i-map.get(s.charAt(i)));
            }
            map.put(s.charAt(i),i);
        }
        return length;
    }
}