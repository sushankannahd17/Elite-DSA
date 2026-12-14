class Solution {
    ArrayList<ArrayList<Integer>> result;
    public ArrayList<ArrayList<Integer>> allPaths(int[][] mat) {
        // code here
        result=new ArrayList<>();
        
        int R=mat.length, C=mat[0].length;
        solve(0, 0, R, C, mat, new ArrayList<>());
        return result;
    }
    
    private void solve(int row, int col, int R, int C, int[][] grid, ArrayList<Integer> curr) {
        if (row < 0 || row >= R || col < 0 || col >= C) {
            return;
        }
        
        curr.add(grid[row][col]);
        if (row==R-1 && col==C-1) {
            result.add(new ArrayList<>(curr));
            return;
        }
        
        solve(row+1, col, R, C, grid, new ArrayList<>(curr));
        solve(row, col+1, R, C, grid, new ArrayList<>(curr));
        curr.remove(curr.size()-1);
    }
}