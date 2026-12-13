class Solution {
    public int rob(int[] nums) {
        int dp[]=new int[nums.length+1];
        Arrays.fill(dp,-1);
        if(nums.length < 1){
            return 0;
        }
        return helper(nums , 0,dp);
    }
    public int helper(int[] nums, int index,int dp[]) {
        if(index >= nums.length){
            return 0;
        }
        if(dp[index] != -1){
            return dp[index];
        }
        return dp[index] = Math.max(nums[index]+ helper(nums,index+2,dp) , helper(nums,index+1,dp) );
    
}
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna