/**
 * Problem: Reverse Vowels of a String
 * Platform: LeetCode #345
 * Link: https://leetcode.com/problems/reverse-vowels-of-a-string/
 * Difficulty: Easy
 *
 * Time: O(n)
 * Space: O(n)
 */



class ReverseVowelsOfAString {
    public static String reverseVowels(String s) {
        char c[]=s.toCharArray();
        int l=0;
        int r=s.length()-1;
        while(l<r){
            while(l<r && !isVowel(c[l])){
                l++;
            }
            while(l<r && !isVowel(c[r])){
                r--;
            }
            char ch=c[l];
            c[l]=c[r];
            c[r]=ch;
            l++;
            r--;
        }
        return String.valueOf(c);
        
    }
    private static boolean isVowel(char ch) {
    ch = Character.toLowerCase(ch);
    return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
}
public static void main(String[] args) {
    String s="Softwavess";
    System.out.println(reverseVowels(s));
}
}