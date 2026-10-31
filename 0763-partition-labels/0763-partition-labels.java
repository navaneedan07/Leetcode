class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] lastInd = new int[26];
        Arrays.fill(lastInd, -1);
        for(int i=0; i<s.length(); i++) {
            lastInd[s.charAt(i)-'a'] = i;
        }
        List<Integer> ls = new ArrayList<>();
        int size = 0, end = 0;
        for(int i=0; i<s.length(); i++) {
            size++;
            end = Math.max(lastInd[s.charAt(i)-'a'], end);
            if(end == i) {
                ls.add(size);
                size = 0;
            }
        }
        return ls;
    }
}