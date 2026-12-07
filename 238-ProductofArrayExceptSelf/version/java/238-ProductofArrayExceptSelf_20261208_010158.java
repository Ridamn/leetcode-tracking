// Last updated: 12/8/2026, 1:01:58 AM
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3        int n = nums.length;
4        int[] ans = new int[n];
5        Arrays.fill(ans, 1);
6        int pre = 1;
7        for(int i=0; i<n; i++){
8            ans[i] = pre;
9            pre *= nums[i];
10        }
11        
12        int post = 1;
13        for(int j=n-1; j>=0; j--){
14            ans[j] *= post;
15            post *= nums[j];
16        }
17        return ans;
18    }
19}