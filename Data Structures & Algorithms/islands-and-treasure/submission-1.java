/*
## LeetCode 286 – Walls and Gates

### Approach: Multi-Source BFS

Use **Multi-Source Breadth-First Search** to calculate the shortest distance from every land cell to its nearest treasure chest.

### Algorithm

1. Initialise a queue to store `{row, col}` coordinates.
2. Traverse the entire grid and add all treasure chest cells (`0`) to the queue.
3. Define four possible movement directions: up, down, left and right.
4. Process the queue until it becomes empty:
   - Remove the front cell using `poll()`.
   - Explore its four neighbours.
   - Skip neighbours that are out of bounds.
   - Skip water cells (`-1`) and already visited cells.
   - If a neighbour contains `Integer.MAX_VALUE`, update its distance to the current cell's distance + 1.
   - Add the newly visited cell to the queue.

### Why Multi-Source BFS?

Instead of running BFS separately from every treasure chest, we insert all treasure chests into a single queue initially.

They expand simultaneously, and BFS guarantees that the first time a land cell is reached, its distance is the shortest distance to any treasure chest.

### Visited Tracking

A separate `visited[][]` array is unnecessary.

Once an INF cell is assigned a distance, it is no longer INF. We use this to ensure that each land cell is processed only once.

### Complexity Analysis

- **Time Complexity:** O(m × n) — each cell is visited and enqueued at most once.
- **Space Complexity:** O(m × n) — the queue can hold up to O(m × n) coordinates.

### Key Learning

**Multi-Source BFS pattern:**
- Normal BFS: One initial source.
- Multi-Source BFS: Multiple initial sources in the same queue.
- Both use the same FIFO BFS traversal.

Useful for problems involving shortest distance to the nearest source, such as Walls and Gates, Rotting Oranges and 01 Matrix.
*/
class Solution {
    public void islandsAndTreasure(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();

        // Step 1: Add all treasure chests to the queue
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    queue.offer(new int[]{i, j});
                }
            }
        }

        // Four possible directions: up, down, left, right
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        // Step 2: Perform Multi-Source BFS
        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int row = current[0];
            int col = current[1];

            // Step 3: Explore all four neighbours
            for (int i = 0; i < 4; i++) {

                int newRow = row + dr[i];
                int newCol = col + dc[i];

                // Check boundaries
                if (newRow < 0 || newRow >= m ||
                    newCol < 0 || newCol >= n) {
                    continue;
                }

                // Only visit unvisited land cells
                if (grid[newRow][newCol] == Integer.MAX_VALUE) {

                    grid[newRow][newCol] = grid[row][col] + 1;

                    queue.offer(new int[]{newRow, newCol});
                }
            }
        }
    }
}