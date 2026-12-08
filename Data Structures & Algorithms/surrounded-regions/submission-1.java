class Solution {
    int row;
    int col;

    public void solve(char[][] board) {
        row=board.length;
        col=board[0].length;

        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                if(board[r][c] == 'O' && 
                    (r==0 || r==row-1 || c==0 || c==col-1)){
                        mark(r,c,board);
                    }
            }
        }

        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                if(board[r][c] == 'O'){
                        board[r][c]='X';
                    }
            }
        }

        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                if(board[r][c] == 'T'){
                        board[r][c]='O';
                    }
            }
        }

    }

    void mark(int r, int c, char[][] board){
        if(r<0 || r==row || c<0 || c==col || board[r][c] != 'O'){
            return;
        }
        board[r][c]='T';
        mark(r+1,c,board);
        mark(r-1,c,board);
        mark(r,c+1,board);
        mark(r,c-1,board);
    }
}
