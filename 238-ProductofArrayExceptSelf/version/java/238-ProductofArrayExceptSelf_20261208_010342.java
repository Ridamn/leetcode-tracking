// Last updated: 12/8/2026, 1:03:42 AM
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] l=new int[n];
        l[0]=1;
        for(int i=1;i<nums.length;i++){
            l[i]=nums[i-1]*l[i-1];
        }
        int t=1;
        for(int i=n-1;i>=0;i--){
            l[i]=l[i]*t;
            t=t*nums[i];
        }
        System.gc();
        return l;

    }
}