// Last updated: 12/7/2026, 1:21:07 PM
1class Solution {
2    public int minimumBuckets(String h) {
3        int n = h.length();
4        int ans = 0;
5
6        for(int i=0; i<n; i++){
7            if(h.charAt(i) == 'H'){
8                if(i>0 && h.charAt(i-1) == 'B'){
9                    continue;
10                }
11                if(i+1<n && h.charAt(i+1) == '.'){
12                    ans++;
13                    h = h.substring(0, i+1) + 'B' + h.substring(i+2);
14                }
15                else if(i>0 && h.charAt(i-1) == '.'){
16                    ans++;
17                    h = h.substring(0, i-1) + 'B' + h.substring(i);
18                }
19                else return -1;
20            }
21            // System.out.println(h);
22        }
23        return ans;
24
25    }
26}