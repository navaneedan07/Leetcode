class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int res = 1;
        int l = 0;
        char prev = ' ';
        for(int r=1; r<arr.length; r++) {
            if(arr[r-1] < arr[r]) {
                if(prev == '<')
                    l = r-1;
                prev = '<';
            }
            else if(arr[r-1] > arr[r]) {
                if(prev == '>')
                    l = r-1;
                prev = '>';
            }
            else {
                l = r;
                prev = ' ';
            }
            res = Math.max(res, r-l+1);
        }
        return res;
    }
}