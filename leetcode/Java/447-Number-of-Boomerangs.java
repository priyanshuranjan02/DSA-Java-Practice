class Solution {
    public int numberOfBoomerangs(int[][] points) {
        int result = 0;

        for (int[] p1 : points) {
            Map<Long, Integer> freq = new HashMap<>();

            for (int[] p2 : points) {
                long dx = p1[0] - p2[0];
                long dy = p1[1] - p2[1];

                long distance = dx * dx + dy * dy;

                freq.put(distance, freq.getOrDefault(distance, 0) + 1);
            }

            for (int count : freq.values()) {
                result += count * (count - 1);
            }
        }

        return result;
    }
}