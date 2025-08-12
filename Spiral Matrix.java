// Problem : Given an m x n matrix, return all elements of the matrix in spiral order.


class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList <Integer> list =new ArrayList<>();
        int min_row=0;
        int min_col=0;
        int max_row=matrix.length-1;
        int max_col=matrix[0].length-1;
        int total=matrix.length*matrix[0].length;
        int iterator=0;
        while(iterator<total){
            for(int i=min_row,j=min_col;j<=max_col && iterator<total;j++){
                list.add(matrix[i][j]);
                iterator++;
            }
            min_row++;

            for(int i=min_row,j=max_col;i<=max_row && iterator<total;i++){
                list.add(matrix[i][j]);
                iterator++;
            }
            max_col--;

            for(int i=max_row,j=max_col;j>=min_col && iterator<total;j--){
                list.add(matrix[i][j]);
                iterator++;
            }
            max_row--;

            for(int i=max_row,j=min_col;i>=min_row && iterator<total;i--){
                list.add(matrix[i][j]);
                iterator++;
            }
            min_col++;
        }
        return list;
    }
}