class Solution {
    int row;
    int col;
    Queue<int[]> queue;
    int res;

    public int orangesRotting(int[][] grid) {
        row=grid.length;
        col=grid[0].length;
        queue= new ArrayDeque<>();
        res=0;

        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                if(grid[r][c]==2){
                    queue.add(new int[]{r,c});
                }
            }
        }

        int time=1;

        while(!queue.isEmpty()){
            int length=queue.size();
            for(int i=0;i<length;i++){
                int[] cur= queue.poll();
                int r=cur[0];
                int c=cur[1];
                
                addRoom(r+1,c,time,grid);
                addRoom(r,c+1,time,grid);
                addRoom(r-1,c,time,grid);
                addRoom(r,c-1,time,grid);
            }
            time++;
        }

        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                if(grid[r][c]==1){
                   return -1;
                }
            }
        }

        return res;
    }

    void addRoom(int r, int c, int time, int[][] grid){
        if(r<0 || r==row || c<0 || c==col || grid[r][c]!=1){
            return;
        }
        queue.add(new int[]{r,c});
        grid[r][c]=2;
        if(time>res){
            res=time;
        }
    }
}
