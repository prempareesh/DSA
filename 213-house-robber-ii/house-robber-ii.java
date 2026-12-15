import java.util.Arrays;

class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return nums[0];
        }

        int[] temp1 = new int[n - 1];
        int[] temp2 = new int[n - 1];

        for (int i = 0; i < n; i++) {
            if (i != n - 1) {
                temp1[i] = nums[i];       // Houses 0 to n - 2 (skip last)
            }
            if (i != 0) {
                temp2[i - 1] = nums[i];   // Houses 1 to n - 1 (skip first)
            }
        }

        int[] dp1 = new int[n - 1];
        Arrays.fill(dp1, -1);

        int[] dp2 = new int[n - 1];
        Arrays.fill(dp2, -1);

        int case1 = helper(temp1, temp1.length - 1, dp1);
        int case2 = helper(temp2, temp2.length - 1, dp2);

        return Math.max(case1, case2);
    }

    public int helper(int[] arr, int index, int[] dp) {
        if (index == 0) {
            return arr[0];
        }
        if (index < 0) {
            return 0;
        }
        if (dp[index] != -1) {
            return dp[index];
        }

        int pick = arr[index] + helper(arr, index - 2, dp);
        int notpick = helper(arr, index - 1, dp);

        return dp[index] = Math.max(pick, notpick);
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna