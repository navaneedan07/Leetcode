class Solution {
    boolean check(int[] arr) {
        Arrays.sort(arr);
        for(int i=2; i<arr.length; i++) {
            if(arr[i-1] - arr[i] != arr[i-2] - arr[i-1])
                return false;
        }
        return true;
    }
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> res = new ArrayList<>();
        for(int i=0; i<l.length; i++) {
            int[] arr = new int[r[i]-l[i]+1];
            for(int j=0; j<arr.length; j++) {
                arr[j] = nums[j+l[i]];
            }
            res.add(check(arr));
        }
        return res;
    }
}