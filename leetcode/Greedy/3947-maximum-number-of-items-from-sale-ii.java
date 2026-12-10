import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] freq = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] multiples = new int[n + 1];

        for (int f = 1; f <= n; f++) {
            for (int j = f; j <= n; j += f) {
                multiples[f] += freq[j];
            }
        }

        List<long[]> candidates = new ArrayList<>();

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            int gain = multiples[factor] - 1;

            if (gain > 0 && price <= 2L * minPrice) {
                candidates.add(new long[]{price, gain});
            }
        }

        candidates.sort(Comparator.comparingLong(a -> a[0]));

        long ans = 0;
        long remaining = budget;

        for (long[] candidate : candidates) {
            long price = candidate[0];
            long count = candidate[1];

            long take = Math.min(count, remaining / price);

            ans += 2 * take;
            remaining -= take * price;
        }

        ans += remaining / minPrice;

        return (int) ans;
    }
}