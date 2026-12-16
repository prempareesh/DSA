class Solution {
    public int rob(int[] nums) {
       int dp[]=new int[nums.length+1];
      Arrays.fill(dp , -1);
      return helper(nums , nums.length-1 , dp);
    }
     public int helper(int[] nums , int index , int dp[]) {
        if (index < 0) { // Added: prevents out-of-bounds when index == 1 calls index - 2
            return 0;
        }
        if(index == 0){
            return nums[index];
        }
        if(dp[index] != -1){
            return dp[index];
        }
        int pick = nums[index ] + helper(nums , index-2 , dp);
        int notpick=helper(nums , index-1 ,dp);
    return dp[index] = Math.max(pick , notpick);
}
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna