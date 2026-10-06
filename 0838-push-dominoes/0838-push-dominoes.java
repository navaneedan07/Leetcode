class Solution {
    class Domino {
        char ch;
        int i;
        Domino(char ch, int i) {
            this.ch = ch;
            this.i = i;
        }
    }
    public String pushDominoes(String dominoes) {
        StringBuilder str = new StringBuilder(dominoes);
        Deque<Domino> q =  new ArrayDeque<>();
        for(int i=0; i<dominoes.length(); i++) {
            if(dominoes.charAt(i) != '.') {
                q.offerLast(new Domino(dominoes.charAt(i), i));
            }
        }
        while(!q.isEmpty()) {
            Domino d = q.pollFirst();
            if(d.ch == 'L') {
                if(d.i-1 >= 0 && str.charAt(d.i-1) == '.') {
                    str.setCharAt(d.i-1,'L');
                    q.offerLast(new Domino('L', d.i-1));
                }
            } else {
                if(d.i+1 < str.length() && str.charAt(d.i+1) == '.') {
                    if(d.i+2 < str.length() && str.charAt(d.i+2) == 'L') {
                        q.pollFirst();
                    } else {
                        str.setCharAt(d.i+1, 'R');
                        q.offerLast(new Domino('R',d.i+1));
                    }
                }
            }
        }
        return str.toString();
    }
}