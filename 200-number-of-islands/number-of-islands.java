record Pair(int row, int col) {}

class Solution {
    private int count;
    private int numRows;
    private int numCols;

    public int numIslands(char[][] grid) {
        numRows = grid.length;
        numCols = grid[0].length;

        Set<Pair> vis = new HashSet<>();

        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numCols; j++) {
                if (grid[i][j] == '1') {
                    Pair currPair = new Pair(i, j);

                    //if (!vis.contains(currPair)) {
                        dfs(currPair, vis, grid);
                        count++;
                    //}
                }
            }
        }

        return count;
    }

    public void dfs(Pair pair, Set<Pair> vis, char[][] grid) {
        int row = pair.row();
        int col = pair.col();

        // pretty important
        //if (vis.contains(pair)) return;

        if (row < 0 || row >= numRows || col < 0 || col >= numCols) {
            return;
        }
        if (grid[row][col] == '0') return;

        //vis.add(pair);
        grid[row][col] = '0';

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int[] dir : directions) {
            dfs(new Pair(row + dir[0], col + dir[1]), vis, grid);
        }
    }
}