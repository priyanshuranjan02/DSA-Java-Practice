class Solution {
    static class Interval {
        int left;
        int right;
        int weight;
        int index;

        Interval(int left, int right, int weight, int index) {
            this.left = left;
            this.right = right;
            this.weight = weight;
            this.index = index;
        }
    }

    static class Result {
        long score;
        List<Integer> indices;

        Result(long score, List<Integer> indices) {
            this.score = score;
            this.indices = indices;
        }
    }

    public int[] maximumWeight(List<List<Integer>> intervals) {
        int n = intervals.size();

        List<Interval> arr = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            arr.add(new Interval(
                intervals.get(i).get(0),
                intervals.get(i).get(1),
                intervals.get(i).get(2),
                i
            ));
        }

        arr.sort((a, b) -> {
            if (a.left != b.left) {
                return Integer.compare(a.left, b.left);
            }
            return Integer.compare(a.right, b.right);
        });

        Result[][] dp = new Result[n + 1][5];

        for (int i = 0; i <= n; i++) {
            dp[i][0] = new Result(
                0,
                new ArrayList<>()
            );
        }

        for (int k = 1; k <= 4; k++) {
            dp[n][k] = new Result(
                0,
                new ArrayList<>()
            );
        }

        for (int i = n - 1; i >= 0; i--) {
            for (int k = 1; k <= 4; k++) {
                Result skip = dp[i + 1][k];

                int next = findNext(arr, i + 1, arr.get(i).right);

                Result nextResult = dp[next][k - 1];

                List<Integer> selected = new ArrayList<>();

                selected.add(arr.get(i).index);
                selected.addAll(nextResult.indices);

                Collections.sort(selected);

                Result take = new Result(
                    arr.get(i).weight + nextResult.score,
                    selected
                );

                dp[i][k] = better(skip, take);
            }
        }

        List<Integer> answer = dp[0][4].indices;

        int[] result = new int[answer.size()];

        for (int i = 0; i < answer.size(); i++) {
            result[i] = answer.get(i);
        }

        return result;
    }

    private int findNext(
        List<Interval> arr,
        int start,
        int currentEnd
    ) {

        int left = start;
        int right = arr.size();

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (arr.get(mid).left > currentEnd) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    private Result better(Result a, Result b) {
        if (a.score > b.score) {
            return a;
        }

        if (b.score > a.score) {
            return b;
        }

        if (compare(a.indices, b.indices) <= 0) {
            return a;
        }

        return b;
    }

    private int compare(
        List<Integer> a,
        List<Integer> b
    ) {

        int n = Math.min(a.size(), b.size());

        for (int i = 0; i < n; i++) {
            if (!a.get(i).equals(b.get(i))) {
                return Integer.compare(
                    a.get(i),
                    b.get(i)
                );
            }
        }

        return Integer.compare(
            a.size(),
            b.size()
        );
    }
}