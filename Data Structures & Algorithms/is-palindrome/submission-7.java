class Solution {
    public boolean isPalindrome(String s) {
        /*
        Return true if palindrom, false otherwise
        */

        s = s.toLowerCase();
        int left = 0, right = s.length() - 1;

        while (left <= right) {
            char leftChar, rightChar;

            while (!Character.isLetterOrDigit((leftChar = s.charAt(left)))) {
                left++;

                if (left > s.length() - 1)
                    break;
            }

            while (!Character.isLetterOrDigit((rightChar = s.charAt(right)))) {
                right--;

                if (right < 0)
                    break;
            }

            if (left >= right) {
                break;
            }

            if (leftChar != rightChar)
                return false;

            left++;
            right--;
        }

        return true;
    }
}
