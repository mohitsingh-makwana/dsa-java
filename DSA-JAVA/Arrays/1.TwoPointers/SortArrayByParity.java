/**
 * Problem: Sort Array By Parity
 * Platform: LeetCode #905
 * Link: https://leetcode.com/problems/sort-array-by-parity/
 * Difficulty: Easy
 *
 * Time: O(n)
 * Space: O(1)
 */

class SortArrayByParity {
    public static  int[] sortArrayByParity(int[] nums) {
    int l=0;
    int r=nums.length-1;
    while(l<r){
        if(nums[l]%2==1 && nums[r]%2==0){
            int t=nums[l];
            nums[l]=nums[r];
            nums[r]=t;
            l++;
            r--;
        }
        else if(nums[l]%2==0)l++;
        else r--;
    }
    return nums;
    }
    public static void main(String[] args) {
        int ans[]=sortArrayByParity(new int[]{1,2,3,4,5});
        for(int i:ans){
            System.out.println(i+" ");
        }
    }
}