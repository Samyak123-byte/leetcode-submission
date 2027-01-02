class Solution {
    public String reverseWords(String s) {
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = 0;i<words.length;i++) {
            StringBuilder reversed = new StringBuilder(words[i]);
            reversed.reverse();
            sb.append(reversed);
            
            if (i < words.length - 1) {
                sb.append(" ");
            }
        }

        return sb.toString();
    }
}
