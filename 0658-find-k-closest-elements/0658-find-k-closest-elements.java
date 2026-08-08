class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int l=0;
        int r=arr.length-1;
        List<Integer> ls = new ArrayList<>();
        while(r-l+1 > k) {
            if(Math.abs(arr[l]-x) > Math.abs(arr[r]-x)) {
                l++;
            }
            else {
                r--;
            }
        }
        for(int i=l; i<l+k; i++)
            ls.add(arr[i]);
            
        return ls;
    }
}