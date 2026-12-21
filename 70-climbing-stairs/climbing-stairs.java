class Solution {
    public int climbStairs(int n) {

    //     int[] dp = new int[n+1];
    //     return solve(n,dp);
    // }
    // private int solve(int n, int[] dp){

    //     if(n == 0){
    //         return 1;
    //     }
    //     if(n < 0){
    //         return 0;
    //     }
        
    //     if(dp[n] != 0){
    //         return dp[n];
    //     }
    //     dp[n] = solve(n-1,dp) + solve(n-2,dp);
    //     return dp[n];
    if(n <= 1){
        return 1;
    }
    int[] dp = new int[n+1];
    dp[0] = 1;
    for(int i=1;i<=n;i++){
        if(i == 1){
            dp[i] = dp[i-1];
        }else{
            dp[i] = dp[i-1] + dp[i-2];
        }
    }
    return dp[n];
    }
}