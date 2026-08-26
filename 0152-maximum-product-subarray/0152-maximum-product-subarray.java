class Solution {
    public int maxProduct(int[] nums) {
        int res = Integer.MIN_VALUE;
        int min = 1;
        int max = 1;
        for(int i=0; i<nums.length; i++) {
            if(nums[i]!=0) {
                int temp = min; 
                min = Math.min(Math.min(min*nums[i],max*nums[i]),nums[i]);
                max = Math.max(Math.max(temp*nums[i],max*nums[i]),nums[i]);
                res = Math.max(Math.max(min,max),res);
            }
            else {
                min = 1;
                max = 1;
                res = Math.max(0,res);
            }
        }
        return res==Integer.MIN_VALUE ? 0 : res;
    }
}


// [-2,0,-1]
// -2
//min = -2, max = -2, res = -2
// 0
//min = 1, max = 1, res = 0
// -1
//min = -1, max = -1, res = 0