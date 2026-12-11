class Solution {
    public int fib(int n) {
        if(n<=1){
            return n;
        }
       int prev1=1;
       int prev2=0;
       int curri=0;
       for(int i=2; i<=n; i++){
        curri=prev1+prev2;
        prev2=prev1;
        prev1=curri;
       }
       return curri;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna