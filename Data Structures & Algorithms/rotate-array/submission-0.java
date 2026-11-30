class Solution {
    public void rotate(int[] nums, int k) {
        /**
        You are given an array. Rotate the array to the right by k steps

        Easiest way is to build rotate once then loop k times
        **/

        // 0 -> n - 1 is shifting over by 1

        for (int iter = 0; iter < k; iter++) {
            int end_val = nums[nums.length - 1];

            for (int i = nums.length - 1; i >= 1; i--) {
                nums[i] = nums[i - 1];
            }

            nums[0] = end_val;
    
        }

    }
}