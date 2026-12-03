class Solution {
    
    int rowLen;
    int colLen;
    int ans;

    public int maxAreaOfIsland(int[][] grid) {
        rowLen=grid.length;
        colLen=grid[0].length;

        boolean[][] visited= new boolean[rowLen][colLen];
        
        int[][] directions= {{0,1},{1,0},{0,-1},{-1,0}};

        ans= 0;

        for(int r=0;r<rowLen;r++){
            for(int c=0;c<colLen;c++){
                if(grid[r][c]==1 && !visited[r][c]){
                    dfs(r,c,grid,visited,directions);
                }
            }
        }

        return ans;

    }

    void dfs(int r, int c, int[][] grid, boolean[][] visited, int[][] directions){
        Queue<int[]> queue= new ArrayDeque<>();
        queue.add(new int[]{r,c});
        visited[r][c]=true;
        int curSize=1;
        while(!queue.isEmpty()){
            int[] cur = queue.poll();
            for(int[] dir: directions){
                int row= cur[0]+dir[0];
                int col= cur[1]+dir[1];
                if(row>=0 && row<rowLen && col>=0 && 
                col<colLen && grid[row][col]==1 
                && !visited[row][col]){
                    queue.add(new int[]{row,col});
                    visited[row][col]=true;
                    curSize++;
                }
            }
            if(curSize>ans){
                ans=curSize;
            }
        }
    }
}
