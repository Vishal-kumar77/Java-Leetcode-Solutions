// Problem : Given a positive integer n, generate an n x n matrix filled with elements from 1 to n2 in spiral order.

class Solution {
    public int[][] generateMatrix(int n) {
        int [][]arr=new int[n][n];
        int min_row=0;
        int max_row=n-1;
        int min_col=0;
        int max_col=n-1;
        int index=1;
        while(index<=n*n){
            for(int i=min_row,j=min_col;j<=max_col;j++){
                arr[i][j]=index++;
            }
            min_row++;
            for(int i=min_row,j=max_col;i<=max_row;i++){
                arr[i][j]=index++;
            }
            max_col--;
            for(int i=max_row,j=max_col;j>=min_col;j--){
                arr[i][j]=index++;
            }
            max_row--;
            for(int i=max_row,j=min_col;i>=min_row;i--){
                arr[i][j]=index++;
            }
            min_col++;
        }
        return arr;
    }
}