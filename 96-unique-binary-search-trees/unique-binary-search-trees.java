class Solution {
    HashMap<Integer, Integer> memo = new HashMap<>();

    public int numTrees(int n) {
        if (n == 0) return 1;
        if (n <= 2) return n;
        if (memo.containsKey(n)) {
            return memo.get(n);
        }

        // if n = 3
        // 1, 2, 3
        // for any root:
        // # of right nodes = total # of nodes - root
        // # of left nodes = root - 1

        // multiply # of possible trees on left * # of possible trees on right to get total combinations
        // cuz that's how math works

        int totalTrees = 0;
        for (int i = 1; i <= n; i++) {
            totalTrees += numTrees(i - 1) * numTrees(n - i);
        }
        memo.put(n, totalTrees);
        return totalTrees;
    }
}