class Solution {
    int sum;
    int target;
    HashMap<Key, Integer> map;
    record Key(int i, int total) {}
    int dfs(int i, int total, int[] stones) {
        if(i==stones.length) {
            return Math.abs((sum-total)-total);
        }
        Key k = new Key(i,total);
        if(map.containsKey(k))
            return map.get(k);
        map.put(k, Math.min(dfs(i+1, total + stones[i], stones), dfs(i+1, total, stones)));
        return map.get(k);
    }
    public int lastStoneWeightII(int[] stones) {
        map = new HashMap<>();
        sum = 0;
        for(int s : stones) 
            sum += s;
        return dfs(0,0,stones);
    }
}