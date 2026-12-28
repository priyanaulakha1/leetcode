 sb.length()) {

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