/*
*
*## Max Area of Island – LeetCode 695

### Approach: Depth First Search (DFS)

The objective is to find the largest connected component of land (`1`) in a 2D grid.

Two land cells are connected if they are adjacent horizontally or vertically. Diagonal connections are not considered.

### Intuition

Traverse the grid using nested loops.

Whenever we encounter an unvisited land cell:

1. Start a DFS traversal from that cell.
2. Explore all connected land cells in four directions.
3. Calculate the total number of cells belonging to that island.
4. Update the maximum area using `Math.max(maxArea, area)`.

Unlike Number of Islands, where DFS is used to identify and count connected components, here DFS returns the size of each connected component.

### DFS Implementation

The DFS method returns an integer representing the area of the connected island.

**Base conditions:**

Return `0` if:
- The current row or column is outside the grid.
- The current cell is water (`0`).
- The current cell has already been visited.

**Recursive traversal:**

1. Mark the current cell as visited.
2. Explore all four neighbouring cells:
   - Right: `(row, col + 1)`
   - Left: `(row, col - 1)`
   - Up: `(row - 1, col)`
   - Down: `(row + 1, col)`
3. Add the areas returned by all four recursive calls.
4. Add `1` for the current land cell.

The area calculation is:

`area = 1 + right + left + up + down`

### Important Concepts

**1. Why use a visited array?**

It prevents revisiting cells and ensures that each land cell contributes to the island area exactly once.

**2. Why mark visited before recursive calls?**

Without marking the current cell first, neighbouring DFS calls could revisit it, resulting in repeated traversal or infinite recursion.

**3. Why does DFS return 1 + the neighbouring areas?**

The current cell itself contributes one unit of area. The four recursive calls calculate the area of all connected land cells reachable from it.

**4. Why use Math.max()?**

Every DFS call calculates the area of one complete island. We maintain the largest area encountered throughout the grid.

### Complexity Analysis

Let:
- `m` = number of rows
- `n` = number of columns

**Time Complexity: O(m × n)**

Every cell is visited at most once. Each DFS call checks four neighbours.

**Space Complexity: O(m × n)**

- Visited matrix: O(m × n)
- Recursive DFS call stack: O(m × n) in the worst case.

### Difference: Number of Islands vs Max Area of Island

| Number of Islands (LC 200) | Max Area of Island (LC 695) |
|---|---|
| DFS returns `void` | DFS returns `int` |
| Counts connected components | Calculates component size |
| Increment island count | Return area from DFS |
| Count total islands | Maintain maximum area |

### Key Takeaway

Both problems use the same grid-based DFS pattern.

The important difference is what we do with the DFS result:

- Number of Islands: Count each newly discovered connected component.
- Max Area of Island: Calculate the size of each component and return the maximum.

This connected-component DFS pattern is reusable across many graph and matrix traversal problems.
*
*/
class Solution {

    public int maxAreaOfIsland(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];

        int maxArea = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == 1 && !visited[i][j]) {
                    int area = dfs(grid, visited, i, j);
                    maxArea = Math.max(maxArea, area);
                }
            }
        }

        return maxArea;
    }

    public int dfs(int[][] grid, boolean[][] visited, int row, int col) {

        if (row < 0 || row >= grid.length ||
            col < 0 || col >= grid[0].length) {
            return 0;
        }

        if (grid[row][col] == 0 || visited[row][col]) {
            return 0;
        }

        visited[row][col] = true;

        int right = dfs(grid, visited, row, col + 1);
        int left  = dfs(grid, visited, row, col - 1);
        int up    = dfs(grid, visited, row - 1, col);
        int down  = dfs(grid, visited, row + 1, col);

        return 1 + right + left + up + down;
    }
}
