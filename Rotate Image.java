// Problem : You are given an n x n 2D matrix representing an image, rotate the image by 90 degrees (clockwise).

class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        
       for(int i=0;i<n;i++ ){
         for(int j=i;j<m;j++){
            int temp=matrix[i][j];
            matrix[i][j]=matrix[j][i];
            matrix[j][i]=temp;
         }
       }
       for(int i=0;i<n;i++ ){
         int f=0;
         int l=m-1;
         while(f<l){
            int temp=matrix[i][f];
            matrix[i][f]=matrix[i][l];
            matrix[i][l]=temp;
            f++;
            l--;
         }
       }
    }
}