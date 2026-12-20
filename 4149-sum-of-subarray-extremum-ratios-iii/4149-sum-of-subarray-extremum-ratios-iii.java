class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans = 0;
        long run = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                run++;
            } else {
                run = 1;
            }
            ans += run;
        }

        return ans;
    }
}