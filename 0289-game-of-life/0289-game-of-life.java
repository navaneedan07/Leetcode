class Solution {
    public void gameOfLife(int[][] board) {
        int[][] dir = {{1,0},{0,1},{-1,0},{0,-1},{-1,-1},{1,1},{-1,1},{1,-1}};
        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board[0].length; j++) {
                int cell = board[i][j];
                int liveCnt = 0;
                for(int []d : dir) {
                    int r = i+d[0], c = j+d[1];
                    if(r >=0 && r < board.length && c >= 0 && c < board[0].length) {
                        if(board[r][c] == 1 || board[r][c] == 3)
                            liveCnt++;
                    }
                }
                if(cell == 1 || cell == 3) {
                    if(liveCnt == 2 || liveCnt == 3) {
                        board[i][j] = 3;
                    } else {
                        board[i][j] = 1;
                    }
                }
                else {
                    if(liveCnt == 3) {
                        board[i][j] = 2;
                    }
                }
            }
        }
        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board[0].length; j++) {
                int cell = board[i][j];
                if(cell == 0 || cell == 1)
                    board[i][j] = 0;
                else
                    board[i][j] = 1;
            }
        }
    }
}


// 00 - 0
// 10 - 1
// 01 - 2
// 11 - 3