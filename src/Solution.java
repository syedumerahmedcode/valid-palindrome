public class Solution {

    public boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                /**
                 * ignore non-alphabets for left pointer
                 */
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                /**
                 * ignore non-alphabets for right pointer
                 */
                right--;
            }
            /**
             * Chech if the characters are not matching
             */
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

}
