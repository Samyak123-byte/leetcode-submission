class Solution {
    public String longestPalindrome(String s) {
        int max = 0;
        int start = 0;
        int end = 0;
        int n = s.length(); // Fixed: use full length instead of s.length() - 1

        for (int i = 0; i < n - max; i++) { // Optimized: stop if remaining length <= max
            for (int j = i + max; j < n; j++) { // Optimized: start j where length > max
                if ((j - i + 1) > max && isPalindrome(s, i, j)) {
                    max = j - i + 1;
                    start = i;
                    end = j;
                }
            }
        }
        return s.substring(start, end + 1);
    }

    public boolean isPalindrome(String s, int i, int j) {
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
