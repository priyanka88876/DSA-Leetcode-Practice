class Solution {
    public int totalNQueens(int n) {
         boolean [][]arr = new boolean [n][n];        
        return solve(arr,0,0,n);
    }
    int solve(boolean [][] board ,int c , int row , int n ){
        if(c==n){
            return 1;
        }
        int count = 0 ;
        for(int i = 0 ; i < n ; i++){
            if(safe(board,row,i)){
                board[row][i]=true;
                count+= solve(board,c+1,row+1,n);
                board[row][i]=false;
            }
        }
        return count;
    }
    boolean safe(boolean[][] board , int r , int c){

        for(int i = 0 ; i < r ;i++){
            if(board[i][c]) return false;
        }
        int row = r ;
        int col = c;
        while(row-1>=0&&col-1>=0){
            if(board[row-1][col-1]) return false;
            row--;
                        col--;
        }
        row = r;
        col = c;

        while(row-1>=0&&col+1<board.length){
            if(board[row-1][col+1]) return false;
            row--;
            col++;
        }
        return true;

    }
}
 
        
    