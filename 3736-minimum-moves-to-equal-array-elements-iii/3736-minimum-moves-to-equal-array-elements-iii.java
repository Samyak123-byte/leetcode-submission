class Solution {
    public int minMoves(int[] nums) {
        int n = nums.length;
        int op = 0;
        Arrays.sort(nums);
        int largest = nums[n-1];
        for(int i = 0;i<n;i++){
            while(nums[i] < largest){
                nums[i] = nums[i] + 1;
                op++;
            }
        }
        return op;
    }
}