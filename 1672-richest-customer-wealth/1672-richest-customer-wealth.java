class Solution {
    public int maximumWealth(int[][] accounts) {
        int m = accounts.length;
        int n = accounts[0].length;
        int maximum = 0;
        
        for(int i = 0 ; i < m ; i++){
            int result = 0;
            for(int j = 0 ; j < n ; j++){
                result += accounts[i][j];
            }
            if(maximum<result){
                maximum = result;
            }
        }
        return maximum;
        
    }
}