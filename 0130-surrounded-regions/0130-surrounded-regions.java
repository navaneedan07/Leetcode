class Solution {
    char[][] dfs(int i, int j, char[][] board, int n, int m, boolean[][] visited) {
        if(i<0 || j<0 || i>=n || j>=m || visited[i][j])
            return board;
        
        visited[i][j] = true;
        if(board[i][j]=='O') {
            board[i][j] = '#';
            board = dfs(i+1,j,board,n,m,visited);
            board = dfs(i-1,j,board,n,m,visited);
            board = dfs(i,j+1,board,n,m,visited);
            board = dfs(i,j-1,board,n,m,visited);
        }
        return board;
    }
    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;
        boolean[][] visited = new boolean[n][m];
        for(int i=0; i<m; i++) {
            board = dfs(0,i,board,n,m,visited);
            board = dfs(n-1,i,board,n,m,visited);
        }
        for(int i=0; i<n; i++) {
            board = dfs(i,0,board,n,m,visited);
            board = dfs(i,m-1,board,n,m,visited);
        }
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(board[i][j]=='O')
                    board[i][j] = 'X';
                if(board[i][j]=='#')
                    board[i][j] = 'O';
            }
        }
    }
}