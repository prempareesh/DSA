class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1){
            return nums[0];
        }
        int ans[]=new int[nums.length];
        for(int i=0; i<nums.length; i++){
            if(i != 0){
            ans[i]=nums[i];
        }
        }
        int dp[]= new int[nums.length];
        Arrays.fill(dp,-1);
        int anso1 = helper(ans,nums.length-1 ,dp);
        int ans2[]=new int[nums.length];
        for(int i=0; i<nums.length; i++){
            if(i !=nums.length-1 ){
                ans2[i]=nums[i];
        }
        }
        Arrays.fill(dp,-1);
        int anso2 = helper(ans2,nums.length-1 ,dp);
        return Math.max(anso1 , anso2);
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