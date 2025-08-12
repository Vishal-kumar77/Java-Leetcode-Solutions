// Problem : The n-queens puzzle is the problem of placing n queens on an n x n chessboard such that no two queens attack each other.

// Given an integer n, return the number of distinct solutions to the n-queens puzzle.

class Solution {
    static int count =0;
    public int totalNQueens(int n) {
        count =0;
        int chess[][]=new int [n][n];
        nqueen(chess,0);
        return count;
    }
    public static void nqueen(int [][]chess,int row){
      if(row==chess.length){
        count ++;
        return;
      }
      for(int col=0;col<chess.length;col++){
        if(is_safe(chess,row,col)==true){
          chess[row][col]=1;
          nqueen(chess,row+1);
          chess[row][col]=0;
        }
      }
    }
    public static boolean is_safe(int [][]chess,int row,int col){
      for(int i=row-1,j=col;i>=0;i--){
        if(chess[i][j]==1){
          return false;
        }
      }
      for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
        if(chess[i][j]==1){
          return false;
        }
      }
      for(int i=row-1,j=col+1;i>=0 && j<chess.length;i--,j++){
        if(chess[i][j]==1){
          return false;
        }
      }
      return true;
    }
}