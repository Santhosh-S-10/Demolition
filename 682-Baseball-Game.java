import java.util.*;

class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> record = new ArrayDeque<>();

        for (String op : operations) {
            if (op.equals("+")) {
                int last = record.pop();
                int secondLast = record.peek();
                int sum = last + secondLast;
                record.push(last);
                record.push(sum);
            } else if (op.equals("D")) {
                record.push(2 * record.peek());
            } else if (op.equals("C")) {
                record.pop();
            } else {
                record.push(Integer.parseInt(op));
            }
        }

        int total = 0;
        for (int score : record) {
            total += score;
        }
        return total;
    }
}