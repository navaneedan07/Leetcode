class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] prices = new int[n];
        Arrays.fill(prices,Integer.MAX_VALUE);
        prices[src] = 0; 
        for(int i=0; i<k+1; i++) {
            int[] temp = prices.clone();
            for(int[] curr : flights) {
                if(prices[curr[0]] == Integer.MAX_VALUE)
                    continue;
                if(prices[curr[0]] + curr[2] < temp[curr[1]])
                    temp[curr[1]] = prices[curr[0]] + curr[2];
            }
            prices = temp;
        }
        return prices[dst]==Integer.MAX_VALUE ? -1 : prices[dst];
    }
}