package binary_search;

public class Single_Element {
    /*
     * You are given a sorted array consisting of only integers where every element
     * appears exactly twice, except for one element which appears exactly once.
     * 
     * Return the single element that appears only once.
     * 
     * Your solution must run in O(log n) time and O(1) space.
     * 
     * int start=0;
     * int end=nums.length-1;
     * while (start<end){
     * int mid=start+(end-start)/2;
     * if (mid%2==1){
     * mid--;
     * }
     * if(nums[mid]==nums[mid+1]){
     * start=mid+2;
     * }
     * else {
     * end=mid;
     * }
     * 
     * }
     * return nums[start];
     * 
     * let assume starting point is even if we get mid as odd then we need to mid--
     * here we has two options if mid and mid+1 is same then we are correct mid is
     * starting point so mid and mid+1
     * we need to ignore or else we are wrong mid is end point so end=mid so we need
     * to check
     * 
     */

}
