// Problem : Given an m x n integer matrix matrix, if an element is 0, set its entire row and column to 0's.

class Solution {

    public void setZeroes(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int col0=1;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==0){
                   matrix[i][0]=0;
                   if(j!=0){
                    matrix[0][j]=0;
                   }
                   else{
                    col0=0;
                   }
                }
            }
        }

        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if(matrix[i][j]!=0){
                    if(matrix[0][j]==0 || matrix[i][0]==0){
                        matrix[i][j]=0;
                    }
                }
            }
        }
        for(int j=0;j<matrix[0].length;j++){
            if(matrix[0][0]==0){
                matrix[0][j]=0;
            }
        }
        for(int i=0;i<matrix.length;i++){
            if(col0==0){
                matrix[i][0]=0;
            }
        }

    }
}