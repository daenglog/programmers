import java.util.*;
class Solution {
    public int solution(int[] elements) {
        HashSet<Integer> set = new HashSet<>();
        
        int sum = 0;
        for (int i = 0 ; i < elements.length ; i++) {
            set.add(elements[i]);
            sum += elements[i];
        }
        
        set.add(sum);
        
        for(int i = 1 ; i < elements.length - 1 ; i++) {
            for (int cnt = 0 ; cnt < elements.length ; cnt++) {
                int tmp = elements[cnt];
                for (int j = cnt + 1 ; j <= i + cnt ; j++) {
                    tmp += elements[j%elements.length];
                }
                set.add(tmp);
            }
        }
        
        return set.size();
    }
}