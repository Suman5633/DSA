class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int size = 1 << n;

        // Prerequisite mask for every node
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        // dp[mask] = maximum profit for processed nodes
        int[] dp = new int[size];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Number of already processed nodes
            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                int bit = 1 << i;

                // Skip already processed nodes
                if ((mask & bit) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((mask & pre[i]) == pre[i]) {

                    int newMask = mask | bit;

                    int profit = dp[mask]
                               + score[i] * position;

                    dp[newMask] = Math.max(
                        dp[newMask],
                        profit
                    );
                }
            }
        }

        return dp[size - 1];
    }
}