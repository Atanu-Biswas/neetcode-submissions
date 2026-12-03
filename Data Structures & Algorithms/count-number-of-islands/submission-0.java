class Solution {

    int rowLen;
    int colLen;

    public int numIslands(char[][] grid) {
        rowLen=grid.length;
        colLen=grid[0].length;

        int ans=0;

        boolean[][] visited= new boolean[rowLen][colLen];

        int[][] directions={{0,1},{1,0},{0,-1},{-1,0}};

        for(int r=0;r<rowLen;r++){
            for(int c=0;c<colLen;c++){
                if(grid[r][c]=='1' && !visited[r][c] ){
                    dfs(r,c,visited,grid,directions);
                    ans++;
                }
            }
        }
        return ans;
    }
    void dfs(int r, int c, boolean[][] visited, char[][] grid, int[][] directions){
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{r,c});
        visited[r][c]=true;

        while(!queue.isEmpty()){
            int[] cur= queue.poll();

            for(int[] dir :directions){
                int row=cur[0]+dir[0];
                int col=cur[1]+dir[1];
                if(row>=0 && row<rowLen && col>=0 && col<colLen && grid[row][col]=='1' && 
                !visited[row][col]){
                    queue.add(new int[]{row,col});
                    visited[row][col]=true;
                }
            }
        }

    }
}
