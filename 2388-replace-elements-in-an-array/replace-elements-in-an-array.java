class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> indices = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            indices.put(nums[i], i);
        }

        System.out.println(indices);

        for (int[] operation : operations) {
            int oldNum = operation[0];
            int newNum = operation[1];

            int indexWOldNum = indices.get(oldNum);
            nums[indexWOldNum] = newNum;
            indices.put(newNum, indexWOldNum);
        }
        return nums;
    }
}