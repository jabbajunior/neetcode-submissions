class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        // temperatures represent daily temps on ith day (temp[3] = temp on day 3)
        // return result[] where value at i, is the number of days before a warmer temp appears (strictly increasing)
        // If no day, put 0 instead

        // Want to solve using a monotonic stack + O(n) solution so multiple passes fine, but no nested loop

        int[] result = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();

         for (int i = 0; i < temperatures.length; i++) {

            while (!stack.empty() &&
                    temperatures[i] > temperatures[stack.peek()])
            {
                int index = stack.pop();
                result[index] = i - index;
            }

            stack.push(i);
         }

        return result;
    }
}
