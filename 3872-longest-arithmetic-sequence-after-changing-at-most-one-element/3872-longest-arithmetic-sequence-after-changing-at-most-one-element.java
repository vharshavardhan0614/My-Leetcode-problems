class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] L = new int[n];
        int[] R = new int[n];

        // L[i]: length of the longest arithmetic subarray ending at i
        L[0] = 1;
        L[1] = 2;
        int ans = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } else {
                L[i] = 2;
            }
            ans = Math.max(ans, L[i]);
        }

        // R[i]: length of the longest arithmetic subarray starting at i
        R[n - 1] = 1;
        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } else {
                R[i] = 2;
            }
        }

        // Try replacing nums[i] for each position
        for (int i = 0; i < n; i++) {
            // Case 1: Extend the arithmetic subarray ending at i - 1
            if (i > 0) {
                ans = Math.max(ans, L[i - 1] + 1);
            }
            // Case 2: Extend the arithmetic subarray starting at i + 1
            if (i + 1 < n) {
                ans = Math.max(ans, R[i + 1] + 1);
            }
            // Case 3: Bridge nums[i - 1] and nums[i + 1]
            if (i > 0 && i + 1 < n) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int d = diff / 2;
                    int leftLen = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? L[i - 1] : 1;
                    int rightLen = (i + 2 < n && nums[i + 2] - nums[i + 1] == d) ? R[i + 1] : 1;
                    ans = Math.max(ans, leftLen + 1 + rightLen);
                }
            }
        }

        return ans;
    }
}