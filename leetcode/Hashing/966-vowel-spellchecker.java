class Solution {
    public String[] spellchecker(String[] wordlist, String[] queries) {
        Set<String> words = new HashSet<>();
        Map<String, String> cap = new HashMap<>();
        Map<String, String> vowel = new HashMap<>();

        for(String w : wordlist) {
            words.add(w);

            String lower = w.toLowerCase();
            cap.putIfAbsent(lower, w);

            String pattern = devowel(lower);
            vowel.putIfAbsent(pattern, w);
        }

        String[] ans = new String[queries.length];
        for(int i = 0; i < queries.length; i++) {
            String q = queries[i];

            if(words.contains(q)) {
                ans[i] = q;
            } else {
                String lower = q.toLowerCase();
                if(cap.containsKey(lower)) {
                    ans[i] = cap.get(lower);
                } else {
                    String pattern = devowel(lower);
                    if(vowel.containsKey(pattern)) {
                        ans[i] = vowel.get(pattern);
                    } else {
                        ans[i] = "";
                    }
                }
            }
        }
        return ans;
    }
    private String devowel(String word) {
        StringBuilder sb = new StringBuilder();
        for(char c : word.toCharArray()) {
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                sb.append('*');
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}