class Solution {
    public int ladderLength(
            String beginWord,
            String endWord,
            List<String> wordList) {

        Set<String> set = new HashSet<>(wordList);

        if (!set.contains(endWord)) {
            return 0;
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);

        int steps = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            steps++;

            for (int k = 0; k < size; k++) {
                String word = queue.poll();
                char[] chars = word.toCharArray();

                for (int i = 0; i < chars.length; i++) {
                    char original = chars[i];

                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        chars[i] = ch;

                        String next = new String(chars);

                        if (!set.contains(next)) {
                            continue;
                        }

                        if (next.equals(endWord)) {
                            return steps;
                        }

                        queue.offer(next);
                        set.remove(next);
                    }

                    chars[i] = original;
                }
            }
        }
        return 0;
    }
}