class Solution {
    public int findMaxLength(int[] nums) {
        int one = 0, zero = 0;
        int res = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            if(nums[i] == 0)
                zero++;
            else 
                one++;
            int diff = one - zero;
            if(!map.containsKey(diff)) {
                map.put(diff, i);
            }
            if(diff == 0)
                res = one+zero;
            else 
                res = Math.max(res, i-map.get(diff));
        }
        return res;
    }
}