class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        for(int i = 0; i < n; i++){
            int m = matrix[i].length - 1;
            if(target > matrix[i][m - 1]){
                continue;
            } else{
                int j = 0;
                while(j <= m){
                    int mid = (j + m) / 2;
                    if(matrix[i][mid] == target){
                        return true;
                    } else if(matrix[i][mid] < target){
                        m = mid - 1;
                    } else{
                        j = mid + 1;
                    }
                }
            }
        }

        return false;
    }
}
