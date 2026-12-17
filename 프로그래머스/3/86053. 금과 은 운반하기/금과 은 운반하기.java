class Solution {
    public long solution(int a, int b, int[] g, int[] s, int[] w, int[] t) {
        long left = 0; long right = 400_000_000_000_000L;
        
        while (left <= right) {
            long mid = (left + right) / 2;
            
            if (check(a, b, g, s, w, t, mid)) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        
        return left;
    }
    
    boolean check(int a, int b, int[] g, int[] s, int[] w, int[] t, long mid) {
        long G = 0;
        long S = 0;
        long GS = 0;

        for (int i = 0 ; i < g.length ; i++) {
            if (mid < t[i]) continue;
            
            long capacity = mid / (t[i]*2) + ((mid % (t[i]*2)) / t[i]);
            
            G += Math.min(g[i], w[i]*capacity);
            S += Math.min(s[i], w[i]*capacity);
            GS += Math.min(g[i] + s[i], w[i]*capacity);
        }
        
        return G>=a && S>=b && GS >= a+b;
    }
}