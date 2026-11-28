
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;
        int maxFactor = n;

        // Step 1: Count frequency of factors
        int[] freq = new int[maxFactor + 1];

        int minPrice = Integer.MAX_VALUE;

        for (int[] x : items) {
            freq[x[0]]++;
            minPrice = Math.min(minPrice, x[1]);
        }

        // Step 2: Calculate free item opportunities
        int[] gain = new int[maxFactor + 1];

        for (int i = 1; i <= maxFactor; i++) {
            for (int j = i; j <= maxFactor; j += i) {
                gain[i] += freq[j];
            }
            gain[i]--;
        }

        // Step 3: Sort by price
        Arrays.sort(items, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        long remaining = budget;
        long answer = 0;

        // Step 4: Buy items that provide free items
        for (int[] x : items) {

            int factor = x[0];
            int price = x[1];

            // Skip items that are not profitable
            if (price >= 2L * minPrice) {
                break;
            }

            long available = gain[factor];

            if (available <= 0) {
                continue;
            }

            long buy = Math.min(
                available,
                remaining / price
            );

            answer += buy * 2;
            remaining -= buy * price;
        }

        // Step 5: Buy cheapest items with remaining budget
        answer += remaining / minPrice;

        return (int) answer;
    }
}
