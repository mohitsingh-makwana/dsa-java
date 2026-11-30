/**
 * Problem: Valid Palindrome
 * Platform: LeetCode #125
 * Link: https://leetcode.com/problems/valid-palindrome/
 * Difficulty: Easy
 *
 * Time: O(n)
 * Space: O(1)
 */

class ValidPalindrome {
    public static boolean isPalindrome(String s) {
        s=s.toLowerCase();
        int left=0;
        int right=s.length()-1;
        while(left<right){
            
            while(left<right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while(left<right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }
            if(left>=right)break;
            if(s.charAt(left)!=s.charAt(right))return false;
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args) {
        String s="Madam";
        System.out.println(isPalindrome(s));
    }
}