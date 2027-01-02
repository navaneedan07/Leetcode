class Solution {
    public int secondHighest(String s) {
        int second = -1;
        int first = -1;
        for(char ch : s.toCharArray()) {
            if(Character.isDigit(ch)) {
                int n = ch - '0';
                if(n > first) {
                    second = first;
                    first = n;
                } else if(n != first && n > second) {
                    second = n;
                }
            }
        }
        return second;
    }
}