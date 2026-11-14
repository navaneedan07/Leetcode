class Solution {
    public void nextPermutation(int[] nums) {
        int pivot = 0;
        for(int i=nums.length-2; i>=0; i--) {
            if(nums[i] < nums[i+1]) {
                pivot = i+1;
                break;
            }
        }
        if(pivot == 0) {
            Arrays.sort(nums);
            return;
        }
        int swap = nums.length-1;
        while(nums[swap] <= nums[pivot-1]) {
            swap--;
        }
        int temp = nums[pivot-1];
        nums[pivot-1] = nums[swap];
        nums[swap] = temp;
        Arrays.sort(nums, pivot, nums.length);
    }
}