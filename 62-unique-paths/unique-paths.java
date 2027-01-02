class Solution {
    public int uniquePaths(int m, int n) {
       int t = m + n - 2;
        int r =Math.min(m,n) - 1;
        long ans = 1;
        for(int i=0 ; i<r ; i++)
        {
           ans = ans*(t-i);
           ans = ans/(i+1);
        }
        return (int) ans;
    
        
    }
}