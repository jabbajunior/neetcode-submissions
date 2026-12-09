class Solution {
    public int pivotIndex(int[] nums) {
        // Idea is simple
        // Start from l -> r
        // maintain 2 prefix sums leftSum rightSum that are a sliding window
        // if ever equal, return index
        // If not, return -1


        // Need to preprocess right sum to setup sliding window
        int rightSum = 0;
        for (int i = 1; i < nums.length; i++)
            rightSum += nums[i];


        int leftSum = 0;

        if (leftSum == rightSum)
            return 0;


        for (int i = 1; i < nums.length; i++) {
            leftSum += nums[i-1];
            rightSum -= nums[i];

            if (leftSum == rightSum) {
                return i;
            }

        }

        return -1;
    }
}