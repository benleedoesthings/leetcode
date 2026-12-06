class Solution {
    public List<List<Integer>> ans = new ArrayList<>();

    public void helper(int[] nums, int index, List<Integer> curr) {
        //System.out.println("h(" + index + ", " + curr + ")");

        if (index >= nums.length) {
            ans.add(new ArrayList<>(curr));
            //System.out.println("Got out, added " + curr);
            return;
        }

        curr.add(nums[index]);

        helper(nums, index+1, curr);
        curr.removeLast();
        helper(nums, index+1, curr);
    }

    public List<List<Integer>> subsets(int[] nums) {
/*
def h(index, curr)
    if index >= nums.size:
        make a copy of curr
        add curr to answer set
        return
    
    add nums[index] to curr

    h(index + 1, curr)
    pop last item of curr
    h(index + 1, curr)
*/
        helper(nums, 0, new ArrayList<>());
        return ans;
    }
}