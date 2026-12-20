/*
## Number of Islands – LeetCode 200

### Approach: Depth First Search (DFS)

The problem is to count the number of connected groups of land (`'1'`) in a 2D grid. Two land cells are considered connected only if they are adjacent horizontally or vertically. Diagonal connections do not count.

### Intuition

Traverse the entire grid using nested loops.

Whenever we encounter an unvisited land cell:
1. Increment the island count.
2. Start DFS from that cell.
3. Explore all horizontally and vertically connected land cells.
4. Mark every visited land cell so it is not counted again.

The key observation is that **one DFS traversal explores an entire connected island**. Therefore, we increment the island count only when we discover a new, unvisited land cell.

### DFS Implementation

For every cell, explore its four possible neighbours:

- Right: `(row, col + 1)`
- Up: `(row - 1, col)`
- Left: `(row, col - 1)`
- Down: `(row + 1, col)`

Before exploring a cell, check:
- Whether the row or column is outside the grid boundaries.
- Whether the current cell is water (`'0'`).
- Whether the current cell has already been visited.

If any condition is true, return.

Otherwise, mark the cell as visited and recursively explore all four directions.

### Important Details

**1. Why use a separate `visited` array?**

It prevents revisiting land cells and avoids counting the same island multiple times. It also preserves the original input grid.

**2. Why mark visited before recursive calls?**

Without marking the current cell first, DFS could repeatedly revisit neighbouring cells, potentially causing infinite recursion.

**3. Why increment the island count before DFS?**

The first unvisited land cell encountered represents a newly discovered island. DFS then marks all other cells belonging to that island as visited.

### Complexity Analysis

Let:
- `m` = number of rows
- `n` = number of columns

**Time Complexity: O(m × n)**

Every cell is visited at most once. Each DFS call processes a cell and checks its four neighbours.

**Space Complexity: O(m × n)**

- `visited` array requires O(m × n) space.
- Recursive DFS call stack can also grow up to O(m × n) in the worst case.

### Key Takeaway

Number of Islands is a fundamental grid traversal problem.

The reusable pattern is:

1. Traverse every cell.
2. Find an unvisited valid starting cell.
3. Count a new connected component.
4. Use DFS/BFS to visit the entire component.
5. Mark visited cells to avoid duplicate traversal.

This same connected-component traversal pattern is useful in many graph and matrix problems.
*/
class Solution {

    public int numIslands(char[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];

        int islands = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1' && !visited[i][j]) {
                    islands++;
                    dfs(grid, visited, i, j);
                }
            }
        }

        return islands;
    }

    public void dfs(char[][] grid, boolean[][] visited, int row, int col)  {

        if (row < 0 || row >= grid.length ||
            col < 0 || col >= grid[0].length) {
            return;
        }

        if (grid[row][col] == '0' || visited[row][col]) {
            return;
        }

        visited[row][col] = true;

        dfs(grid, visited, row, col + 1);
        dfs(grid, visited, row - 1, col);
        dfs(grid, visited, row, col - 1);
        dfs(grid, visited, row + 1, col);
    }
}