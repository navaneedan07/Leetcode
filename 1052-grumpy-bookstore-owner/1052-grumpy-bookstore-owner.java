class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int sum = 0, max = 0;
        int l = 0;
        int satisfied = 0; 
        for(int r=0; r<customers.length; r++) {
            if(grumpy[r] != 1)
                satisfied += customers[r];
            else
                sum += customers[r];
            if(r-l+1 > minutes) {
                if(grumpy[l] == 1)
                    sum -= customers[l];
                l++;
            }
            max = Math.max(max, sum);
        }
        return satisfied + max;
    }
}