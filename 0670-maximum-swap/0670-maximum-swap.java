class Solution {
    public int maximumSwap(int num) {
        char[] n = (String.valueOf(num)).toCharArray();
        char max = '0';
        int maxIdx = -1;
        int leftIdx = -1;
        int rightIdx = -1;
        for(int i=n.length-1; i>=0; i--) {
            if(max < n[i]) {
                max = n[i];
                maxIdx = i;
            } else if(max != n[i]) {
                leftIdx = i;
                rightIdx = maxIdx;
            }
        }
        if(leftIdx != -1) {
            char temp = n[rightIdx];
            n[rightIdx] = n[leftIdx];
            n[leftIdx] = temp;
        }
        return Integer.parseInt(String.valueOf(n));
    }
}