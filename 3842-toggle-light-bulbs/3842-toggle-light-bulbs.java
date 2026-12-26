class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];
        List<Integer> res = new ArrayList<>();
        for(int b : bulbs) {
            freq[b]++;
        }
        for(int i=1; i<101; i++) {
            if(freq[i] == 0)
                continue;
            if(freq[i] % 2 != 0) {
                res.add(i);
            }
        }
        return res;
    }
}