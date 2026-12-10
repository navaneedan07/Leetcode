class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=operations.length-1; i>=0; i--) {
            map.put(operations[i][0], map.getOrDefault(operations[i][1], operations[i][1]));
        }
        int[] res = new int[nums.length];
        for(int i=0; i<nums.length; i++) {
            res[i] = nums[i];
            if(map.containsKey(nums[i]))
                res[i] = map.get(nums[i]);
        }
        return res;
    }
}