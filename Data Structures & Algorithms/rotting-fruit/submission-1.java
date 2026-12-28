/*
*
## Approach: Multi-Source BFS

- Count all fresh oranges (`1`) and add all initially rotten oranges (`2`) to a queue.
- Start BFS with all rotten oranges simultaneously, since they spread infection at the same time.
- Process the queue **level by level**. Each BFS level represents one minute.
- At the beginning of each level, store `queue.size()` to capture the number of oranges to process during that minute.
- For each rotten orange, explore its four adjacent cells (up, down, left, right).
- If an adjacent cell contains a fresh orange:
  - Mark it rotten (`2`).
  - Add its coordinates to the queue.
  - Decrement the fresh orange count.
- Increment the elapsed minutes after processing the entire current level.
- Stop when the queue is empty or no fresh oranges remain.
- If fresh oranges remain, return `-1`; otherwise, return the elapsed minutes.

### Complexity Analysis

- **Time Complexity:** O(m × n) — Each cell is visited and processed at most once.
- **Space Complexity:** O(m × n) — The queue can hold up to O(m × n) coordinates.

### Key Concepts

- Multi-Source BFS
- Level-order traversal
- Queue-based graph traversal
- Shortest distance / minimum time propagation

**Important:** `int size = queue.size()` ensures that newly rotten oranges are processed in the next minute, not the current one. This models simultaneous infection correctly.</
*/

class Solution {
    public int orangesRotting(int[][] grid) {
        int freshFruits = 0;
        int rowLen = grid.length;
        int colLen = grid[0].length;
        int minutes = 0;
        Queue<int[]> queue = new LinkedList<>();
        for(int i =0;i<rowLen;i++)
        {
            for(int j=0;j<colLen;j++)
            {
                if(grid[i][j]==1)
                {
                    freshFruits++;
                }else if(grid[i][j]==2)
                {
                    queue.offer(new int[]{i,j});
                }
            }
        }

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while(!queue.isEmpty() && freshFruits>0)
        {
            int size = queue.size();
            for(int j=0;j<size;j++)
            {
                int[] current = queue.poll();
                int row = current[0];
                int col = current[1];
            for(int i = 0;i<=3;i++)
            {
                int newRow = row + dr[i];
                int newCol = col + dc[i];

                if(newRow<0 ||newRow>=rowLen || newCol<0 || newCol>=colLen){
                    continue;
                }
                if(grid[newRow][newCol] == 1)
                {
                    grid[newRow][newCol] = 2;
                    queue.offer(new int[]{newRow,newCol});
                    freshFruits--;
                }
            }
            }
                        minutes++;
        }
        if(freshFruits>0)
        return -1;
        else
        return minutes;
    }
}
