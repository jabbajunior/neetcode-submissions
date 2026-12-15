class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        // temperatures represent daily temps on ith day (temp[3] = temp on day 3)
        // return result[] where value at i, is the number of days before a warmer temp appears (strictly increasing)
        // If no day, put 0 instead

        // Want to solve using a monotonic stack + O(n) solution so multiple passes fine, but no nested loop

        int[] result = new int[temperatures.length];

        for (int i = 0; i < temperatures.length; i++) {
            
            int curTemp = temperatures[i];

            for (int j = i + 1; j < temperatures.length; j++) {
                if (curTemp < temperatures[j]) {
                    result[i] = (j-i);
                    break;
                }
            }
        }

        return result;
    }
}
