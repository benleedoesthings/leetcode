class Solution {
    public int numTrees(int n) {
        if (n == 0) return 1;
        if (n <= 2) return n;
        // if n = 3
        // 1, 2, 3
        // for any root:
        // # of right nodes = total # of nodes - root
        // # of left nodes = root - 1

        int totalTrees = 0;
        for (int i = 1; i <= n; i++) {
            //System.out.println("left: " + numTrees(i - 1));
            //System.out.println("right: " + numTrees(n - i));
            totalTrees += numTrees(i - 1) * numTrees(n - i);
        }
        return totalTrees;
    }
}