class Solution {
    public int maximizeSquareArea(int m, int n, int[] hFences, int[] vFences) {
        int[] h = addBoundaries(hFences, m);
        int[] v = addBoundaries(vFences, n);

        Set<Integer> hGaps = new HashSet<>();
        for(int i = 0; i < h.length; i++) {
            for(int j = i + 1; j < h.length; j++) {
                hGaps.add(h[j] - h[i]);
            }
        }
        int maxSide = -1;

        for(int i = 0; i < v.length; i++) {
            for(int j = i + 1; j < v.length; j++) {
                int gap = v[j] - v[i];
                if(hGaps.contains(gap)) {
                    maxSide = Math.max(maxSide, gap);
                }
            }
        }
        if(maxSide == -1) {
            return -1;
        }
        long MOD = 1_000_000_007;
        return (int) ((maxSide * 1L * maxSide) % MOD);
    }
    private int[] addBoundaries(int[] fences, int max) {
        int[] arr = new int[fences.length + 2];
        arr[0] = 1;
        arr[arr.length - 1] = max;

        for(int i = 0; i < fences.length; i++) {
            arr[i + 1] = fences[i];
        }
        Arrays.sort(arr);
        return arr;
    }
}