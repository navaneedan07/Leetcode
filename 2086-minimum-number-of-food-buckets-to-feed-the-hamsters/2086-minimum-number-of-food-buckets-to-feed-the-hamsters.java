class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int buckets = 0;
        for(int i=0; i<n; i++) {
            if(arr[i] == 'H') {
                if(i>0 && arr[i-1] == 'F')
                    continue;
                if(i<n-1 && arr[i+1] == '.') {
                    buckets++;
                    arr[i+1] = 'F'; 
                }
                else if(i>0 && arr[i-1] == '.') {
                    buckets++;
                    arr[i-1] = 'F';
                }
                else
                    return -1;
            }
        }
        return buckets;
    }
}