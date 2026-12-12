class Solution {
    public int[] runningSum(int[] nums) {
        int a=nums[0];
        for(int i=1;i<nums.length;i++){
            nums[i]=nums[i]+a;
            a=nums[i];
        }
        return nums;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna