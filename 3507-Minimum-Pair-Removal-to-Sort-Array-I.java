class Solution {
    public int minimumPairRemoval(int[] nums) {
        int n = nums.length;
        int operations = 0;

        while (true) {
            // 1. Check if the array is non-decreasing
            boolean sorted = true;
            for (int i = 0; i < n - 1; i++) {
                if (nums[i] > nums[i + 1]) {
                    sorted = false;
                    break;
                }
            }
            if (sorted) {
                return operations;
            }

            // 2. Find the leftmost adjacent pair with the minimum sum
            int minSum = Integer.MAX_VALUE;
            int minIdx = 0;
            for (int i = 0; i < n - 1; i++) {
                int sum = nums[i] + nums[i + 1];
                if (sum < minSum) {
                    minSum = sum;
                    minIdx = i;
                }
            }

            // 3. Merge the pair and shift elements to the left
            nums[minIdx] = minSum;
            for (int j = minIdx + 1; j < n - 1; j++) {
                nums[j] = nums[j + 1];
            }

            n--;          // Active array size shrinks by 1
            operations++; // Count the operation
        }
    }
}