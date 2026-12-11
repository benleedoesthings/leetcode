class Solution {
public:
    int maxAreaOfIsland(vector<vector<int>>& grid) {
        int count = 0;
        set<pair<int, int>> visited;
        int n = grid.size();
        int m = grid.at(0).size();
        
        int maxArea = 0;
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 0) {
                    continue;
                }
                
                if (!visited.count({i, j})) {
                    int result = dfs(grid, visited, i, j);
                    maxArea = max(result, maxArea);
                    count++;
                }
            }
        }
        
        return maxArea;
    }
    //start at 0,0
    int dfs(vector<vector<int>>& grid, set<pair<int, int>>& visited, int sr, int sc) {
        if (visited.count({sr, sc})) {
            return 0;
        }
        
        int rowUp = sr - 1;
        int rowDown = sr + 1;
        int colLeft = sc - 1;
        int colRight = sc + 1;
        
        int tempArea = 1;
        visited.insert({sr, sc});
        
        if (rowUp >= 0 && grid[rowUp][sc] == 1) {
            tempArea += dfs(grid, visited, rowUp, sc);
        }
        if (rowDown <= grid.size() - 1 && grid[rowDown][sc] == 1) {
            tempArea += dfs(grid, visited, rowDown, sc);
        }
        if (colLeft >= 0 && grid[sr][colLeft] == 1) {
            tempArea += dfs(grid, visited, sr, colLeft);
        }
        if (colRight <= grid.at(0).size() - 1 && grid[sr][colRight] == 1) {
            tempArea += dfs(grid, visited, sr, colRight);
        }
        
        return tempArea;
    }
};