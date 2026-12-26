class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int m=matrix.length;
        int n=matrix[0].length;
        int low=matrix[0][0];
        int high=matrix[m-1][n-1];
        int result=-1;
        while(low<=high){
            int guess=(low+high)/2;
            int ans=fun(matrix,m,n,guess);
            if(ans<k){
                low=guess+1;
            }else{
                result=guess;
                high=guess-1;

            }
        }
        return result;
        
    }

    int fun(int[][]matrix,int m,int n,int guess){
        int row=m-1;
        int col=0;
        int count=0;
        while(row>=0 && col<n){
            if(matrix[row][col]<=guess){
                count+=row+1;
                col++;
            }else{
                row--;
            }
        }
        return count;
    }
}