class Solution {
    public int majorityElement(int[] nums) {
        int count=0;
        int cand =0;
        for(int curr: nums) {
            if(count==0)
                cand=curr;
            if(curr == cand)
                count++;
            else
                count--;
        }
        return cand;
    }
}