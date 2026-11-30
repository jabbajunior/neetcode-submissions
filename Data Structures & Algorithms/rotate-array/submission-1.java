class Solution {
    public void rotate(int[] nums, int k) {
        // Move each element to where it should be in a temporary array
        // Then copy back over to original

        int len = nums.length;

        int[] copy = new int[len];

        for (int i = 0; i < nums.length; i++) {
            int pos = (i + k) % len;

            copy[pos] = nums[i];
        }

        System.arraycopy(copy, 0, nums, 0, len);
    }
}