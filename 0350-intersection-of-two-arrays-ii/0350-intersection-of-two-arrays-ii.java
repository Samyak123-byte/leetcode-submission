class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int freqArr[] = new int[1001];
        for(int num:nums1){
            freqArr[num]++;
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int num:nums2){
            if(freqArr[num] > 0){
                list.add(num);
                freqArr[num]--;
            }
        }
        int n = list.size();
        int res[] = new int[n];
        for(int i = 0;i<n;i++){
            res[i] = list.get(i);
        }
        return res; 
    }
}