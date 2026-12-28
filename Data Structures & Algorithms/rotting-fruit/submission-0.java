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
