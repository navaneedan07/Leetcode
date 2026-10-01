class Solution {
    int sum;
    int target;
    HashMap<Key, Integer> map;
    record Key(int i, int total) {}
    int dfs(int i, int total, int[] stones) {
        if(i==stones.length) {
            return Math.abs((sum-total)-total);
        }
        if(map.containsKey(new Key(i,total)))
            return map.get(new Key(i,total));
        map.put(new Key(i,total), Math.min(dfs(i+1, total + stones[i], stones), dfs(i+1, total, stones)));
        return map.get(new Key(i,total));
    }
    public int lastStoneWeightII(int[] stones) {
        map = new HashMap<>();
        sum = 0;
        for(int s : stones) 
            sum += s;
        return dfs(0,0,stones);
    }
}