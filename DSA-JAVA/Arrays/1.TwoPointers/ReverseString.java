/**
 * Problem: Reverse String
 * Platform: LeetCode #344
 * Link: https://leetcode.com/problems/reverse-string/
 * Difficulty: Easy
 *
 * Time: O(n)
 * Space: O(1)
 */

class ReverseString {
    public static void reverseString(char[] s) {
        int l=0;
        int r=s.length-1;
        while(l<r){
            char ch=s[l];
            s[l]=s[r];
            s[r]=ch;

            l++;
            r--;
        }
    }
    public static void main(String[] args) {
        char c[]="Madam".toCharArray();
        reverseString(c);
        System.out.println(String.valueOf(c));
    }
}
