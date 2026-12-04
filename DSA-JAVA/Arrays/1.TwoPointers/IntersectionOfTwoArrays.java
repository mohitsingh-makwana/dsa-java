/**
 * Problem: ntersection of Two Arrays
 * Platform: LeetCode #349
 * Link: https://leetcode.com/problems/intersection-of-two-arrays/
 * Difficulty: Easy
 *
 * Time: O(n)
 * Space: O(n)
 */

import java.util.*;
class IntersectionOfTwoArrays {
    public static int[] intersection(int[] nums1, int[] nums2) {
     Arrays.sort(nums1);
     Arrays.sort(nums2);
    int i=0,j=0;
    ArrayList<Integer> ans=new ArrayList<>();
     while(i<nums1.length && j<nums2.length)   {
        while(!ans.isEmpty() && i<nums1.length && nums1[i]==ans.get(ans.size()-1)){
            i++;
        }
        while(!ans.isEmpty() && j<nums2.length && nums2[j]==ans.get(ans.size()-1)){
            j++;
        }
        if(i>=nums1.length || j>=nums2.length)break;
        if(nums1[i]==nums2[j]){
            ans.add(nums1[i]);
            i++;
            j++;
        }
        else if(nums1[i]<nums2[j]){
            i++;
        }
        else{
            j++;
        }
     }


    int a[]=new int[ans.size()];
    i=0;
    while(i<a.length){
        a[i]=ans.get(i);
        i++;
    }
    return a; 
    }

    public static void main(String[] args) {
        int ans[]=intersection(new int[]{2,3,4,2}, new int[]{2,3,4,3});
        for(int i:ans){
            System.out.println(i+" ");
        }
    }

}