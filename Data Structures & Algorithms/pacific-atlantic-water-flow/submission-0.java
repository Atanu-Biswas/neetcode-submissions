class Solution {

    boolean[][] pac;
    boolean[][] atl;
    int row;
    int col;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        row= heights.length;
        col= heights[0].length;
        pac= new boolean[row][col];
        atl= new boolean[row][col];

        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                if(r==0 || c==0){
                    dfs(r,c,pac,heights,heights[r][c]);
                }
                if(r==row-1 || c==col-1){
                    dfs(r,c,atl,heights,heights[r][c]);
                }
            }
        }
        List<List<Integer>> res= new ArrayList<>();
        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                if(pac[r][c] && atl[r][c]){
                    res.add(new ArrayList<>(List.of(r,c)));
                }
            }
        }
        return res;
    }

    void dfs(int r, int c, boolean[][] visited,int[][] heights,int prevHeight){
        if(r<0 || r==row ||c<0 || c==col || visited[r][c]==true || heights[r][c]<prevHeight ){
            return;
        }

        visited[r][c]=true;

        dfs(r,c+1,visited,heights,heights[r][c]);
        dfs(r,c-1,visited,heights,heights[r][c]);
        dfs(r+1,c,visited,heights,heights[r][c]);
        dfs(r-1,c,visited,heights,heights[r][c]);
    }
}
