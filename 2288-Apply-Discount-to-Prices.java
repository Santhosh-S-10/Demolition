import java.util.*;

class Solution {
    public String discountPrices(String sentence, int discount) {
        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                result.append(' ');
            }

            String word = words[i];
            if (isPrice(word)) {
                long price = Long.parseLong(word.substring(1));
                double discounted = price * (100.0 - discount) / 100.0;
                result.append(String.format(Locale.US, "$%.2f", discounted));
            } else {
                result.append(word);
            }
        }

        return result.toString();
    }

    private boolean isPrice(String word) {
        if (word.length() < 2 || word.charAt(0) != '$') {
            return false;
        }
        for (int i = 1; i < word.length(); i++) {
            if (!Character.isDigit(word.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}