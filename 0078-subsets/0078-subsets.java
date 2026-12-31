class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        sub(nums, res, new ArrayList<>(), 0);
        return res;
    }

    public void sub(int[] nums, List<List<Integer>> res, List<Integer> curr, int i) {
        if (i == nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }
        int ele = nums[i];
        sub(nums, res, curr, i + 1);
        curr.add(nums[i]);
        sub(nums, res, curr, i + 1);
        curr.remove(curr.size() - 1);
    }
}