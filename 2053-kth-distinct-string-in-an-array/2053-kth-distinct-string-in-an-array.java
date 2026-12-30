class Solution {
    public String kthDistinct(String[] arr, int k) {
        Set<String> set = new LinkedHashSet<>();
        Set<String> seen = new HashSet<>();
        for(String s : arr) {
            if(!seen.add(s))
                set.remove(s);
            else
                set.add(s);
        }
        int idx = 1;
        for(String res : set) {
            if(idx == k)
                return res;
            idx++;
        }
        return "";
    }
}