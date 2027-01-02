              }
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