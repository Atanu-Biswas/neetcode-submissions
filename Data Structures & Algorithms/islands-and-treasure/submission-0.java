class Solution {

    Queue<int[]> queue;
    boolean[][] visited;
    int row;
    int col;

    public void islandsAndTreasure(int[][] grid) {
        row= grid.length;
        col= grid[0].length;
        queue= new ArrayDeque<>();
        visited= new boolean[row][col];

        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                if(grid[r][c]==0){ 
                    queue.add(new int[]{r,c});
                    visited[r][c]=true;
                }
            }
        }

        int dest=1;
        while(!queue.isEmpty()){
            int size= queue.size();
            for(int i=0;i<size;i++){

                int[] cur= queue.poll();
                int r=cur[0];
                int c=cur[1];

                addRoom(r+1,c,dest,grid);
                addRoom(r,c+1,dest,grid);
                addRoom(r-1,c,dest,grid);
                addRoom(r,c-1,dest,grid);
            }
            dest++;
        }
    }

    void addRoom(int r, int c, int dest, int[][] grid){
            if(r<0 || r==row || c<0 || c==col || visited[r][c] || grid[r][c] == -1){
                return;
            }
            grid[r][c]=dest;
            queue.add(new int[]{r,c});
            visited[r][c]=true;
    }
}
