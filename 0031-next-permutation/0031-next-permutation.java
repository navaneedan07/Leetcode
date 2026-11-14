class Solution {
    int[] reverse(int start, int end, int[] nums) {
        while(start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
        return nums;
    }
    public void nextPermutation(int[] nums) {
        int pivot = 0;
        for(int i=nums.length-2; i>=0; i--) {
            if(nums[i] < nums[i+1]) {
                pivot = i+1;
                break;
            }
        }
        if(pivot == 0) {
            nums = reverse(0, nums.length-1, nums);
            return;
        }
        int swap = nums.length-1;
        while(nums[swap] <= nums[pivot-1]) {
            swap--;
        }
        int temp = nums[pivot-1];
        nums[pivot-1] = nums[swap];
        nums[swap] = temp;
        nums = reverse(pivot, nums.length-1, nums);
    }
}