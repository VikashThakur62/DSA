class Solution {
    int[] prefix;
    int total;
    Random random;
    public Solution(int[] w) {
        prefix = new int[w.length];
        random = new Random();
        total = 0;
        for (int i = 0; i < w.length; i++) {
            total += w[i];
            prefix[i] = total;
        }
    }
    public int pickIndex() {
        int target = random.nextInt(total) + 1;
        int left = 0;
        int right = prefix.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (prefix[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}