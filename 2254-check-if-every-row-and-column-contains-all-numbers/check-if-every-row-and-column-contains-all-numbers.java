class Solution {
    public boolean checkValid(int[][] matrix) {
        int n=matrix.length;
        //check column
        for(int i=0;i<n;i++){
            HashSet<Integer> set=new HashSet<>();
            for(int j=0;j<n;j++){
                int element=matrix[i][j];
                if(!set.add(element)){
                    return false;
                }
            }
        }
        //check row
        for(int i=0;i<n;i++){
            HashSet<Integer> set=new HashSet<>();
            for(int j=0;j<n;j++){
                int element=matrix[j][i];
                if(!set.add(element)){
                    return false;
                }
            }
        }
        return true;
    }
}