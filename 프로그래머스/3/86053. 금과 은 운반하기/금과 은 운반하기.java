class Solution {
    public long solution(int a, int b, int[] g, int[] s, int[] w, int[] t) {
        long answer = -1;
        
        long left = 1; long right = 400_000_000_000_000L;
        
        while (left <= right) {
            long mid = (left + right) / 2;
            
            if (check(mid, a, b, g, s, w, t)) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        
        return left;
    }
    
    boolean check (long mid, int a, int b, int[] g, int[] s, int[] w, int[] t) {
        long G = 0;
        long S = 0;
        long GS = 0;
        
        for (int i = 0 ; i < g.length ; i++) {
            long cnt = mid / (t[i]*2);
            
            if (mid % (t[i] * 2) >= t[i]) {
                cnt += 1;
            }
            
            if (cnt == 0) continue;
            
            G += Math.min(w[i] * cnt, g[i]);
            S += Math.min(w[i] * cnt, s[i]);
            GS += Math.min(w[i] * cnt, g[i] + s[i]);
        }
        
        if (G >= a && S >= b && GS >= a+b) {
            return true;
        }
        
        return false;
    }
}