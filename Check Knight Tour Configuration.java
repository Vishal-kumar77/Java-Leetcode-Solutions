// Problem : There is a knight on an n x n chessboard. In a valid configuration, the knight starts at the top-left cell of the board and visits every cell on the board exactly once.

// You are given an n x n integer matrix grid consisting of distinct integers from the range [0, n * n - 1] where grid[row][col] indicates that the cell (row, col) is the grid[row][col]th cell that the knight visited. The moves are 0-indexed.

// Return true if grid represents a valid configuration of the knight's movements or false otherwise.

class Solution {
    public boolean checkValidGrid(int[][] grid) {
        return knight_tour(grid,0,0,grid.length,0);
    }
    public static boolean knight_tour(int [][]grid,int row,int col,int n,int move){
        if(row<0 || col<0 || row>=n || col>=n || grid[row][col]!=move){
            return false;
        }
        if(grid[row][col]==n*n-1){
            return true;
        }

        boolean ans1=knight_tour(grid,row-2,col+1,n,move+1);
        boolean ans2=knight_tour(grid,row-1,col+2,n,move+1);
        boolean ans3=knight_tour(grid,row+1,col+2,n,move+1);
        boolean ans4=knight_tour(grid,row+2,col+1,n,move+1);
        boolean ans5=knight_tour(grid,row+2,col-1,n,move+1);
        boolean ans6=knight_tour(grid,row+1,col-2,n,move+1);
        boolean ans7=knight_tour(grid,row-1,col-2,n,move+1);
        boolean ans8=knight_tour(grid,row-2,col-1,n,move+1);

        return ans1 || ans2 || ans3 || ans4 || ans5 || ans6 || ans7 || ans8;
    }
}