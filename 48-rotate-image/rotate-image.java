class Solution { //transpose reverse each row
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        
        for(int i=0;i<n;i++){
            int left=0;
            int right=n-1;
            while(left<right){
            int temp=matrix[i][left];
            matrix[i][left]=matrix[i][right];
            matrix[i][right]=temp;
            left++;
            right--;
            }
        }

        
    }
}
// 0 1 2
// -----
//0 1 4 7 transpose
//1 2 5 8
//2 3 6 9
// reverse row