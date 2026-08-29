class Solution {
    List<List<String>> ls = new ArrayList<>();
    char[][] board;
    HashSet<Integer> col = new HashSet<>();
    HashSet<Integer> posD = new HashSet<>();
    HashSet<Integer> negD = new HashSet<>();
    void dfs(int r, int n) {
        if(r==n) {
            List<String> ls1 = new ArrayList<>();
            for(int i=0; i<r; i++) {
                ls1.add(new String(board[i]));
            }
            ls.add(ls1);
            return;
        }
        for(int c=0; c<n; c++) {
            if(col.contains(c) || posD.contains(r+c) || negD.contains(r-c))
                continue;
            board[r][c] = 'Q';
            col.add(c);
            posD.add(r+c);
            negD.add(r-c);
            dfs(r+1,n);
            board[r][c] = '.';
            col.remove(c);
            posD.remove(r+c);
            negD.remove(r-c);
        }
    }
    public List<List<String>> solveNQueens(int n) {
        board = new char[n][n];
        for(int r=0; r<n; r++)
            Arrays.fill(board[r],'.');
        dfs(0,n);
        return ls;
    }
}