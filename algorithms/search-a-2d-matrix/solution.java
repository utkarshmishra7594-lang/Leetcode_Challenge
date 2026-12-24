class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length;//no of rows
        int n=matrix[0].length;//no of columns
        int low=0;
        int high=m*n-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            int row=mid/n;//index of row
            int col=mid%n;//index of column
            if(matrix[row][col]==target){
                return true;
            }else if(matrix[row][col]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }

        }
        return false;

        
    }
}