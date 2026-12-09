/*
realizations I had which prevented me from solving on first attempt:
- Did grid[m][n] instead of grid[i][j]
- Wrote just i, j instead of new Pair(i, j) (ew java)
- Counted ALL spaces on the grid instead of ONLY oranges i.e. 1's and 2's (I counted 0's)
*/

record Pair(int row, int col) {}

class Solution {
    private boolean inBounds(int row, int col, int m, int n, int[][] grid) {
        boolean boundCheck = (row >= 0 && row < m) && (col >= 0 && col < n);
        return boundCheck && grid[row][col] != 0;
    }

    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int numOranges = 0;

        Queue<Pair> queue = new ArrayDeque<>();
        HashSet<Pair> vis = new HashSet<>();
        int time = 0;

        // Find all sources (2's)
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    Pair rotten = new Pair(i, j);
                    queue.add(rotten);
                    vis.add(rotten);
                }

                if (grid[i][j] == 2 || grid[i][j] == 1) {
                    numOranges++;
                }
            }
        }

        // bfs
        while (!queue.isEmpty() && vis.size() < numOranges) {
            int currSize = queue.size();
            for (int i = 0; i < currSize; i++) {
                Pair curr = queue.remove();
                int row = curr.row();
                int col = curr.col();

                // Enqueue 4 directions
                if (inBounds(row+1, col, m, n, grid) && !vis.contains(new Pair(row+1, col))) {
                    Pair pair = new Pair(row+1, col);
                    queue.add(pair);
                    vis.add(pair);
                }
                if (inBounds(row, col+1, m, n, grid) && !vis.contains(new Pair(row, col+1))) {
                    Pair pair = new Pair(row, col+1);
                    queue.add(pair);
                    vis.add(pair);
                }
                if (inBounds(row-1, col, m, n, grid) && !vis.contains(new Pair(row-1, col))) {
                    Pair pair = new Pair(row-1, col);
                    queue.add(pair);
                    vis.add(pair);
                }
                if (inBounds(row, col-1, m, n, grid) && !vis.contains(new Pair(row, col-1))) {
                    Pair pair = new Pair(row, col-1);
                    queue.add(pair);
                    vis.add(pair);
                }
            }
            time++;
        }

        if (vis.size() < numOranges) {
            return -1;
        }

        return time;
    }
}