class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;
        int cs = 0;

        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        for(int i = 0;i<n;i++){
            cs += nums[i];
            int rem = ((cs % k) + k) % k;

            if(map.containsKey(rem)){
                sum += map.get(rem);
            }
            map.put(rem,map.getOrDefault(rem,0)+1);
        }
        return sum;
    }
}