class Solution {
    record Key(int a, int b) {}
    public boolean isValidSudoku(char[][] board) {
        HashMap<Key, HashSet<Character>> mapBox = new HashMap<>();
        for(int i=0; i<9; i++) {
            HashSet<Character> setRow = new HashSet<>();
            HashSet<Character> setCol = new HashSet<>();
            for(int k=0; k<9; k++) {
                if(board[i][k] != '.') {
                    if(setRow.contains(board[i][k])) return false;
                    setRow.add(board[i][k]);
                }
                if(board[k][i] != '.') {
                    if(setCol.contains(board[k][i])) return false;
                    setCol.add(board[k][i]);
                }
                if(board[i][k] != '.') {
                    int a = i/3, b = k/3;
                    Key key = new Key(a,b);
                    if(!mapBox.containsKey(key))
                        mapBox.put(key,new HashSet<>());
                    if(mapBox.get(key).contains(board[i][k]))
                        return false;
                    mapBox.get(key).add(board[i][k]);
                }
            }
        }
        return true;
    }
}