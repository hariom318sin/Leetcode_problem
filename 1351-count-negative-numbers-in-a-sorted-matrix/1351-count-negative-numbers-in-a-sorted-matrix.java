class Solution {
    public int countNegatives(int[][] grid) {

        int Count = 0;
        for(int i=0;i<grid.length;i++){
            int low=0;
            int high=grid[i].length-1;
            while(low<=high){
                int mid=low+(high-low)/2;
                if(grid[i][mid]>=0){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
            Count+=(grid[i].length-low);
        }
        // int n = grid.length;
        // int m = grid[0].length;
        // int i = n - 1;
        // int j = 0;
        // while (i >= 0 && j < m) {
        //     if (grid[i][j] < 0) {
        //         Count += (m - j);
        //         i--;
        //     } else {
        //         j++;
        //     }
        // }
        return Count;
    }
}