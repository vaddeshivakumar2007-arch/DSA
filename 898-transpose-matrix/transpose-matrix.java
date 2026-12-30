class Solution {
    public int[][] transpose(int[][] matrix) {
        int a = matrix.length;
        int b = matrix[0].length;
        int[][] result = new int[b][a];
        for(int i=0;i<b;i++){
            for(int j=0;j<a;j++){
                result[i][j]=matrix[j][i];
            }
        }
        return result;
    }
}