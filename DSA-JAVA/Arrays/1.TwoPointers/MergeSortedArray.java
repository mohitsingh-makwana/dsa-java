/**
 * Problem: Merge Sorted Array
 * Platform: LeetCode #88
 * Link: https://leetcode.com/problems/merge-sorted-array/
 * Difficulty: Easy
 *
 * Time: O(n)
 * Space: O(1)
 */


class MergeSortedArray {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=m-1,j=n-1,k=nums1.length-1;
       

        while(i>=0 && j>=0){
            if(nums1[i]>nums2[j]){
                nums1[k--]=nums1[i--];
            }
            else{
                nums1[k--]=nums2[j--];
            }
        }

        while(i>=0)nums1[k--]=nums1[i--];
        while(j>=0)nums1[k--]=nums2[j--];
    }
    public static void main(String[] args) {
        int ar[]=new int[]{1,2,8,0,0,0};
        merge(ar,3,new int[]{4,0,10},3);

        for(int i:ar){
            System.out.println(i+" ");
        }
    }
}


