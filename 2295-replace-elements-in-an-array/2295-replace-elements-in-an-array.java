class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int[] op : operations) {
            int a = op[0];
            int b = op[1];
            int index = map.get(a);
            nums[index] = b;
            map.remove(a);
            map.put(b, index);
        }
        return nums;
    }
}