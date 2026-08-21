class Solution {
    public int longestMountain(int[] arr) {
        int l = 1;
        int length = 0;
        int[] left = new int[arr.length];
        int[] right = new int[arr.length];
        Arrays.fill(left,1);
        Arrays.fill(right,1);
        for(int r=arr.length-2; r>=0; r--) {
            if(arr[l-1]<arr[l]) {
                left[l] += left[l-1];
            }
            if(arr[r+1]<arr[r]) {
                right[r] += right[r+1]; 
            }
            l++;
        }
        for(int i=0; i<arr.length; i++) {
            if(left[i]>1 && right[i]>1)
                length = Math.max(length,left[i]+right[i]-1);
        }
        return length;
    }
}