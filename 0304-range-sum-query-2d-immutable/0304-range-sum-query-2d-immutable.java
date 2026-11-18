class NumMatrix {
    int[][] p;
    int n,m;
    public NumMatrix(int[][] matrix) {
        n = matrix.length;
        m = matrix[0].length;
        p = new int[n+1][m+1];
        for(int i=0; i<n+1; i++) {
            Arrays.fill(p[i],0);
        }
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                p[i+1][j+1] = p[i+1][j] + p[i][j+1] - p[i][j] + matrix[i][j];
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        return p[row2+1][col2+1] - p[row1][col2+1] - p[row2+1][col1] + p[row1][col1];
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */