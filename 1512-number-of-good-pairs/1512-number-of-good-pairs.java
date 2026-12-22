class Solution {
    public int numIdenticalPairs(int[] nums) {
        int sum = 0;
        int n = nums.length;
        int res[][] = new int[n][2];
        for(int i = 0;i<n;i++){
            for(int j = i+1;j<n;j++){
                if(nums[i] == nums[j] && i<j){
                    res[i] = new int[]{i,j};
                    sum++;
                }
            }
        }
        return sum;
    }
}