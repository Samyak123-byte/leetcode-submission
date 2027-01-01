class Solution {
    public int numberOfPairs(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        int m = nums2.length;
        int good_pairs = 0;
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                int sum = nums2[j] * k;
                if(nums1[i] % sum == 0){
                    good_pairs++;
                }
            }
        }
        return good_pairs;
    }
}