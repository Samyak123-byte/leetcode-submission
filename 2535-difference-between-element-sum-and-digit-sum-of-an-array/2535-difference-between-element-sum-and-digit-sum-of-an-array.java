class Solution {
    public int differenceOfSum(int[] nums) {
        int n = nums.length;
        int element = 0;
        int digit = 0;

        for(int i = 0;i<n;i++){
            element += nums[i];
        }
        for (int num : nums) {
            while (num > 0) {
                digit += num % 10; 
                num /= 10;            
            }
        }
        return Math.abs(element - digit);
    }
}