class Solution {
public:
    int numIslands(vector<vector<char>>& grid) {
        //every island will have 4 adjacency element
        //visit every element in the grid
        //if already visisted, skip
        //for every new 1 that exists and until the graph exploration ends for new islands
        //increment count
        
        int count = 0;
        set<pair<int, int>> visited;
        int n = grid.size();
        int m = grid.at(0).size();
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == '0') {
                    continue;
                }
                
                if (!visited.count({i, j})) {
                    dfs(grid, visited, i, j);
                    cout << "added 1 to count" << endl;
                    count++;
                }
            }
        }
        
        return count;
    }
    //start at 0,0
    void dfs(vector<vector<char>>& grid, set<pair<int, int>>& visited, int sr, int sc) {
        if (visited.count({sr, sc})) {
            return;
        }
        
        int rowUp = sr - 1;
        int rowDown = sr + 1;
        int colLeft = sc - 1;
        int colRight = sc + 1;
        cout << "checking: " << sr << " " << sc <<endl;
        
        visited.insert({sr, sc});
        
        if (rowUp >= 0 && grid[rowUp][sc] == '1') {
            dfs(grid, visited, rowUp, sc);
        }
        if (rowDown <= grid.size() - 1 && grid[rowDown][sc] == '1') {
            dfs(grid, visited, rowDown, sc);
        }
        if (colLeft >= 0 && grid[sr][colLeft] == '1') {
            dfs(grid, visited, sr, colLeft);
        }
        if (colRight <= grid.at(0).size() - 1 && grid[sr][colRight] == '1') {
            dfs(grid, visited, sr, colRight);
        }
    }
};