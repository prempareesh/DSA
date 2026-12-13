class Solution {
    public int climbStairs(int n) {
        if(n <=1){
            return 1;
        }
        int dp[]=new int[n+1];
         int prev1=1;
        int prev2=1;
        int curr=0;
        for(int i=2; i<=n; i++){
              curr=prev1 + prev2;
             prev1=prev2;
             prev2=curr;
        }
        return curr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna