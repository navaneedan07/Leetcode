class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int n = tokens.length;
        int l = 0;
        int r = n - 1;
        int score = 0;
        int maxScore = 0;
        while (l <= r) {
            if (tokens[l] <= power) {
                power -= tokens[l];
                score += 1;
                maxScore = Math.max(maxScore, score);
                l++;
            } else if (score > 0) {
                power += tokens[r];
                score -= 1;
                r--;
            } else {
                return maxScore;
            }
        }
        return maxScore;
    }
}