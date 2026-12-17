class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Left: Longest arithmetic subarray ending at i
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            left[i] = 2;

            if (i >= 2 &&
                nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {

                left[i] = left[i - 1] + 1;
            }
        }

        // Right: Longest arithmetic subarray starting at i
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;

            if (i + 2 < n &&
                nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {

                right[i] = right[i + 1] + 1;
            }
        }

        // Replace first or last element
        int ans = Math.max(left[n - 2], right[1]) + 1;

        // Try replacing every middle element
        for (int i = 1; i < n - 1; i++) {

            int best = Math.max(left[i - 1],
                                right[i + 1]) + 1;

            int diff = nums[i + 1] - nums[i - 1];

            // Check whether both sides can be joined
            if (diff % 2 == 0) {

                int d = diff / 2;

                int a = 1;
                int b = 1;

                // Extend left side
                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == d) {

                    a = left[i - 1];
                }

                // Extend right side
                if (i + 2 < n &&
                    nums[i + 2] - nums[i + 1] == d) {

                    b = right[i + 1];
                }

                best = Math.max(best, a + b + 1);
            }

            ans = Math.max(ans, best);
        }

        return ans;
    }
}