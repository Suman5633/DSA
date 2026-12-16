class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Calculate non-decreasing length from left
        for (int i = 0; i < n; i++) {
            left[i] = 1;

            if (i > 0 && nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Step 2: Calculate non-decreasing length from right
        for (int i = n - 1; i >= 0; i--) {
            right[i] = 1;

            if (i < n - 1 && nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Step 3: Find maximum without replacement
        int ans = 1;

        for (int x : left) {
            ans = Math.max(ans, x);
        }

        // Step 4: Try replacing one element
        ans = Math.min(n, ans + 1);

        // Step 5: Try connecting left and right parts
        for (int i = 1; i < n - 1; i++) {

            if (nums[i - 1] <= nums[i + 1]) {

                int len = left[i - 1] + 1 + right[i + 1];

                ans = Math.max(ans, len);
            }
        }

        return ans;
    }
}