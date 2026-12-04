import java.util.*;

class Solution {
    private Set<String> wordSet;
    private int maxWordLen;
    private Map<Integer, List<String>> memo;

    public List<String> wordBreak(String s, List<String> wordDict) {
        this.wordSet = new HashSet<>(wordDict);
        this.memo = new HashMap<>();
        this.maxWordLen = 0;

        for (String word : wordDict) {
            maxWordLen = Math.max(maxWordLen, word.length());
        }

        return dfs(s, 0);
    }

    private List<String> dfs(String s, int start) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> results = new ArrayList<>();
        if (start == s.length()) {
            results.add("");
            return results;
        }

        int maxEnd = Math.min(s.length(), start + maxWordLen);
        for (int end = start + 1; end <= maxEnd; end++) {
            String word = s.substring(start, end);
            if (wordSet.contains(word)) {
                List<String> nextSentences = dfs(s, end);
                for (String next : nextSentences) {
                    if (next.isEmpty()) {
                        results.add(word);
                    } else {
                        results.add(word + " " + next);
                    }
                }
            }
        }

        memo.put(start, results);
        return results;
    }
}