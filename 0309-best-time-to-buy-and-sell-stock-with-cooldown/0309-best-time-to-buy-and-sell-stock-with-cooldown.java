class Solution {
    record Key(int i, boolean isBuying) {}
    HashMap<Key, Integer> map;
    int dfs(int i, boolean isBuying, int[] prices) {
        if(i>=prices.length)
            return 0;
        Key k = new Key(i, isBuying);
        if(map.containsKey(k))
            return map.get(k);
        int cool = dfs(i+1, isBuying, prices);
        int val = 0;
        if(isBuying) {
            val = dfs(i+1, false, prices) - prices[i];
        } else {
            val = dfs(i+2, true, prices) + prices[i];
        }
        map.put(k,Math.max(cool,val));
        return map.get(k);
    }
    public int maxProfit(int[] prices) {
        map = new HashMap<>();
        return dfs(0,true,prices);
    }
}