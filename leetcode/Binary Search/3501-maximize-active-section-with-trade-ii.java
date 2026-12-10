import java.util.*;

class Solution {
    private static class Group {
        int start, length;
        Group(int start, int length) { this.start = start; this.length = length; }
    }

    private static class SparseTable {
        private final int[][] st;
        SparseTable(int[] nums) {
            int n = nums.length;
            int maxLog = (n <= 1) ? 1 : (32 - Integer.numberOfLeadingZeros(n - 1)) + 1;
            st = new int[maxLog + 1][n];
            System.arraycopy(nums, 0, st[0], 0, n);
            for (int i = 1; i <= maxLog; i++) {
                for (int j = 0; j + (1 << i) <= n; j++) {
                    st[i][j] = Math.max(st[i - 1][j], st[i - 1][j + (1 << (i - 1))]);
                }
            }
        }
        int query(int l, int r) {
            int len = r - l + 1;
            int i = 31 - Integer.numberOfLeadingZeros(len);
            return Math.max(st[i][l], st[i][r - (1 << i) + 1]);
        }
    }

    public List<Integer> maxActiveSectionsAfterTrade(String s, int[][] queries) {
        int n = s.length();
        int ones = 0;
        for (int i = 0; i < n; i++) if (s.charAt(i) == '1') ones++;

        List<Group> zeroGroups = new ArrayList<>();
        int[] zeroGroupIndex = new int[n];
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '0') {
                if (i > 0 && s.charAt(i - 1) == '0') {
                    zeroGroups.get(zeroGroups.size() - 1).length++;
                } else {
                    zeroGroups.add(new Group(i, 1));
                }
            }
            zeroGroupIndex[i] = zeroGroups.size() - 1;
        }

        List<Integer> ans = new ArrayList<>();

        if (zeroGroups.isEmpty()) {
            for (int i = 0; i < queries.length; i++) ans.add(ones);
            return ans;
        }

        int m = zeroGroups.size() - 1;
        SparseTable st = null;
        if (m > 0) {
            int[] mergeLengths = new int[m];
            for (int i = 0; i < m; i++) {
                mergeLengths[i] = zeroGroups.get(i).length + zeroGroups.get(i + 1).length;
            }
            st = new SparseTable(mergeLengths);
        }

        for (int[] query : queries) {
            int l = query[0];
            int r = query[1];

            int lGroup = zeroGroupIndex[l];
            int rGroup = zeroGroupIndex[r];

            int left = (lGroup == -1) ? -1
                    : zeroGroups.get(lGroup).length - (l - zeroGroups.get(lGroup).start);
            int right = (rGroup == -1) ? -1
                    : r - zeroGroups.get(rGroup).start + 1;

            int rBoundary = (s.charAt(r) == '1') ? rGroup : rGroup - 1;
            int startAdj = lGroup + 1;
            int endAdj = rBoundary - 1;

            int activeSections = ones;

            if (s.charAt(l) == '0' && s.charAt(r) == '0' && lGroup + 1 == rGroup) {
                activeSections = Math.max(activeSections, ones + left + right);
            } else if (startAdj <= endAdj && st != null) {
                activeSections = Math.max(activeSections, ones + st.query(startAdj, endAdj));
            }

            if (s.charAt(l) == '0' && lGroup + 1 <= rBoundary) {
                activeSections = Math.max(activeSections, ones + left + zeroGroups.get(lGroup + 1).length);
            }
            if (s.charAt(r) == '0' && lGroup < rGroup - 1) {
                activeSections = Math.max(activeSections, ones + right + zeroGroups.get(rGroup - 1).length);
            }

            ans.add(activeSections);
        }

        return ans;
    }
}