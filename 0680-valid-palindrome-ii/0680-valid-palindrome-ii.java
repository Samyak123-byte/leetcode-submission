class Solution {
    public boolean validPalindrome(String s) {
        int n = s.length();
        int start = 0;
        int end = n - 1;

        while(start < end){
            if(s.charAt(start) == s.charAt(end)){
                start++;
                end--;
            }else{
                return ispalindrome(s,start+1,end) || ispalindrome(s,start,end-1);
            }
        }
        return true;
    }

    private boolean ispalindrome(String s,int left,int right) {
        while(left < right){
            if(s.charAt(left) == s.charAt(right)){
                left++;
                right--;
            }else{
                return false;
            }
        }
        return true;
    }
}