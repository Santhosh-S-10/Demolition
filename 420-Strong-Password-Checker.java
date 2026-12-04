class Solution {
    public int strongPasswordChecker(String password) {
        int n = password.length();

        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        for (int i = 0; i < n; i++) {
            char c = password.charAt(i);
            if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
        }

        int missing = (hasLower ? 0 : 1) + (hasUpper ? 0 : 1) + (hasDigit ? 0 : 1);

        // Collect lengths of repeating character sequences of length >= 3
        java.util.List<Integer> repeats = new java.util.ArrayList<>();
        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && password.charAt(j) == password.charAt(i)) {
                j++;
            }
            int len = j - i;
            if (len >= 3) {
                repeats.add(len);
            }
            i = j;
        }

        if (n < 6) {
            // Insertions can fix repeats and supply missing character types
            int insertNeeded = 6 - n;
            return Math.max(insertNeeded, missing);
        }

        if (n <= 20) {
            int replaceNeeded = 0;
            for (int len : repeats) {
                replaceNeeded += len / 3;
            }
            return Math.max(replaceNeeded, missing);
        }

        // n > 20: must delete at least (n - 20) characters
        int deletes = n - 20;
        int remainingDeletes = deletes;
        int[] runLens = new int[repeats.size()];
        for (int k = 0; k < repeats.size(); k++) {
            runLens[k] = repeats.get(k);
        }

        // Priority 1: runs with length % 3 == 0 (1 deletion saves 1 replacement)
        for (int k = 0; k < runLens.length && remainingDeletes > 0; k++) {
            if (runLens[k] >= 3 && runLens[k] % 3 == 0) {
                int toDelete = Math.min(remainingDeletes, 1);
                runLens[k] -= toDelete;
                remainingDeletes -= toDelete;
            }
        }

        // Priority 2: runs with length % 3 == 1 (2 deletions save 1 replacement)
        for (int k = 0; k < runLens.length && remainingDeletes > 0; k++) {
            if (runLens[k] >= 3 && runLens[k] % 3 == 1) {
                int toDelete = Math.min(remainingDeletes, 2);
                runLens[k] -= toDelete;
                remainingDeletes -= toDelete;
            }
        }

        // Priority 3: remaining runs (3 deletions save 1 replacement)
        for (int k = 0; k < runLens.length && remainingDeletes > 0; k++) {
            if (runLens[k] >= 3) {
                int toDelete = Math.min(remainingDeletes, runLens[k] - 2);
                runLens[k] -= toDelete;
                remainingDeletes -= toDelete;
            }
        }

        int replaceNeeded = 0;
        for (int len : runLens) {
            if (len >= 3) {
                replaceNeeded += len / 3;
            }
        }

        return deletes + Math.max(replaceNeeded, missing);
    }
}