class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth,
                            int need1, int need2) {

        // Option 1: Buy individual items only
        long costA = (long) need1 * cost1
                   + (long) need2 * cost2;

        // Option 2: Buy combined items only
        long costB = (long) Math.max(need1, need2) * costBoth;

        // Option 3: Buy combined items for shared requirements
        int common = Math.min(need1, need2);

        long costC = (long) common * costBoth
                   + (long) (need1 - common) * cost1
                   + (long) (need2 - common) * cost2;

        return Math.min(costA, Math.min(costB, costC));
    }
}