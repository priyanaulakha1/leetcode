// class Solution {
//     public String reverseWords(String s) {
//         String[] arr = s.trim().split("\\s+");
//         StringBuilder str = new StringBuilder();
//         for(int i=arr.length-1; i>=0; i--){
//             str.append(arr[i]).append(" ");
//         }
//         return str.toString().trim();
//     }
// }



// without using stringBuilder
// class Solution {
//     public String reverseWords(String s) {
//         String[] arr=s.trim().split("\\s+");
//         int i=0;int j=arr.length-1;
//         while(i<j){
//             String temp=arr[i];
//             arr[i]=arr[j];
//             arr[j]=temp;
//             i++;
//             j--;
//         }
//         return String.join(" ",arr);
//     }
// }


class Solution {
    public String reverseWords(String s) {

        int l = 0;
        int r = s.length() - 1;

        // Remove leading spaces
        while(l <= r && s.charAt(l) == ' ') {
            l++;
        }

        // Remove trailing spaces
        while(r >= l && s.charAt(r) == ' ') {
            r--;
        }

        // Remove multiple spaces
        StringBuilder sb = new StringBuilder();

        while(l <= r) {
            if(s.charAt(l) != ' ') {
                sb.append(s.charAt(l));
            }
            else if(sb.length() > 0 &&
                    sb.charAt(sb.length()-1) != ' ') {
                sb.append(' ');
            }
            l++;
        }

        // Reverse entire string
        int i = 0;
        int j = sb.length() - 1;

        while(i < j) {
            char temp = sb.charAt(i);
            sb.setCharAt(i, sb.charAt(j));
            sb.setCharAt(j, temp);
            i++;
            j--;
        }

        // Reverse individual words
        int start = 0;
        int end = 0;

        while(end <= sb.length()) {

            if(end == sb.length() || sb.charAt(end) == ' ') {

                int p = start;
                int q = end - 1;

                while(p < q) {
                    char temp = sb.charAt(p);
                    sb.setCharAt(p, sb.charAt(q));
                    sb.setCharAt(q, temp);
                    p++;
                    q--;
                }

                start = end + 1;
            }

            end++;
        }

        return sb.toString();
    }
}