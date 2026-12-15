class Solution {
    public int rob(int[] nums) {
        int dp[]=new int[nums.length+1];
        int n = nums.length;
        if (n == 1) {
            return nums[0];
        }
        Arrays.fill(dp,-1);

        // Case 1: Rob houses from index 0 to n - 2 (skip last house)
        int case1 = helper(nums, n - 2, 0,dp);
        Arrays.fill(dp,-1);
        // Case 2: Rob houses from index 1 to n - 1 (skip first house)
        int case2 = helper(nums, n - 1, 1,dp);

        return Math.max(case1, case2);
    }

    public int helper(int[] nums, int index, int start, int dp[]) {
        if (index == start) {
            return nums[index];
        }
        if (index < start) {
            return 0;
        }
        if(dp[index] != -1){
            return dp[index];
        }

        int pick = nums[index] + helper(nums, index - 2, start,dp);
        int notpick = helper(nums, index - 1, start , dp);

        return dp[index] = Math.max(pick, notpick);
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna