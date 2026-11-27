
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] dp = new int[budget + 1];

        for (int i = 0; i < n; i++) {

            int factor = items[i][0];
            int price = items[i][1];

            int free = 0;

            // Count free items
            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % factor == 0) {
                    free++;
                }
            }

            int[] next = dp.clone();

            // Unbounded knapsack with activation bonus
            for (int b = price; b <= budget; b++) {

                // Buy additional copies
                next[b] = Math.max(
                    next[b],
                    next[b - price] + 1
                );

                // Buy the first copy and receive free items
                next[b] = Math.max(
                    next[b],
                    dp[b - price] + 1 + free
                );
            }

            dp = next;
        }

        int ans = 0;

        for (int count : dp) {
            ans = Math.max(ans, count);
        }

        return ans;
    }
}
