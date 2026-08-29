class Solution {
    int rows,cols;
    HashSet<String> set = new HashSet<>();
    boolean dfs(int i, int r, int c, char[][] board, String word) {
        if(i==word.length())
            return true;
        if(r<0 || c<0 || r>=rows || c>=cols || board[r][c]!=word.charAt(i) || set.contains(r+","+c))
            return false;
        set.add(r+","+c);
        boolean res = dfs(i+1,r+1,c,board,word) ||
                dfs(i+1,r-1,c,board,word) ||
                dfs(i+1,r,c+1,board,word) ||
                dfs(i+1,r,c-1,board,word);
        set.remove(r+","+c);
        return res;
    }
    public boolean exist(char[][] board, String word) {
        rows = board.length;
        cols = board[0].length;
        for(int r=0; r<rows; r++) {
            for(int c=0; c<cols; c++) {
                if(dfs(0,r,c,board,word))
                    return true;
            }
        }
        return false;
    }
}