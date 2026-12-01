class Solution {
    public void reverseString(char[] s) {
        // Reverse in place with O(1) memory

        int start = 0, end = s.length - 1;

        while (start < end) {
            char temp = s[start];
            s[start] = s[end];
            s[end] = temp;


            start++;
            end--;
        }
    }
}