public class App {
    public static void main(String[] args) throws Exception {
        /**
         * A pharese is a palindrome if, after converting all uppercase characters to
         * lowercase characters and removing all alphanumeric characters, it reads the
         * same forward and backward. Alphanumeric characters include letters and
         * numbers.
         * 
         * Given a string s, return true if it is a palindrom or fals eotherwise.
         * 
         * input="A man, a plan, a canal: Panama"
         * output:true
         * Explanation: "amanaplanacanalpanama" is a palindrome.
         * 
         * input="race a car"
         * output:false
         * Explanation: "raceacar" is not a palindrome.
         * 
         * input=""
         * output:true
         * Explanation: inout is an empty string after removing non-alphanumeric
         * characters. Since an empty strings reads the same forward and backward, it is
         * a palindrome.
         */
        String input = "A man, a plan, a canal: Panama";
        Solution solution = new Solution();
        boolean output = solution.isPalindrome(input);
        System.out.println("Hello, World!");
        System.out.println("Is the given string: [" + input + "] a palindrome: " + output);
    }
}
