class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        // tickets where in order of a queue 0 = start, n-1 = back of line
        // tickets stores amount of tickets people want
        // 1 second per ticket, and after buying 1 goes to back of the line
        // return time taken for person at position k to finish buying tickets

        // How to keep track of kth person? 

        Deque<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < tickets.length; i++) {
            queue.add(i);
        }

        int timeToBuy = 0;

        while (tickets[k] > 0) {
            int index = queue.remove();
            tickets[index]--;
            timeToBuy++;


            if (tickets[index] > 0) {
                queue.add(index);
            } 
        }

        return timeToBuy;


    }
}