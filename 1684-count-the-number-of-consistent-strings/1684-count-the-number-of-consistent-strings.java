class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int count = 0;
        for(int i = 0;i< words.length;i++){
            String word = words[i];
            int valid = 0;

            for(int j = 0;j<word.length();j++){
                char ch = word.charAt(j);
                if(allowed.contains(String.valueOf(ch))){
                    valid++;
                }
            }
            if(valid == word.length()){
                count++;
            }
        }
        return count;
    }
}