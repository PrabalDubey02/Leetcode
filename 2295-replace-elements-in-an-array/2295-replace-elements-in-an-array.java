class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] op : operations) {
            int old = op[0];
            int val = op[1];

            int index = map.get(old);

            nums[index] = val;

            map.remove(old);
            map.put(val, index);
        }

        return nums;
    }
}