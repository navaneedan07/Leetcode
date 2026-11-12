class Solution {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> res = new ArrayList<>();
        int len = res.size();
        int curr = 1;
        while(len < n) {
            res.add(curr);
            if(curr * 10 <= n)
                curr *= 10;
            else {
                while(curr == n || curr%10 == 9)
                    curr /= 10;
                curr++;
            }
            len = res.size();
        }
        return res;
    }
}