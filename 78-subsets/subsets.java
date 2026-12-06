class Solution {
    public List<List<Integer>> ans = new ArrayList<>();

    public void helper(int[] nums, int index, List<Integer> curr) {
        if (index == nums.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        curr.add(nums[index]);

        helper(nums, index+1, curr);
        curr.removeLast();
        helper(nums, index+1, curr);
    }

    public List<List<Integer>> subsets(int[] nums) {
        helper(nums, 0, new ArrayList<>());
        return ans;
    }
}