class Solution {
    public int climbStairs(int n) {
    //  Memoization O(n)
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

    //Tabulation O(n)
    // if(n <= 1){
    //     return 1;
    // }
    // int[] dp = new int[n+1];
    // dp[0] = 1;
    // for(int i=1;i<=n;i++){
    //     if(i == 1){
    //         dp[i] = dp[i-1];
    //     }else{
    //         dp[i] = dp[i-1] + dp[i-2];
    //     }
    // }
    // return dp[n];

    //Recursion(exponantional) (not optimal)
    // if(n <= 1){
    //     return 1;
    // }
    // return climbStairs(n-1) + climbStairs(n-2);

    //basic
    if(n <= 1){
        return 1;
    }
    int a = 1;
    int b = 1;
    for(int i=2;i<=n;i++){
        int temp = a+b;
        a = b;
        b = temp;
    }
    return b;
    }
}