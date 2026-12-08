import java.util.*;
class Solution {
    public int solution(int[] elements) {
        HashSet<Integer> set = new HashSet<>();
        
        for (int start = 0 ; start < elements.length ; start++) {
            int sum = 0;
            
            for (int length = 1 ; length <= elements.length ; length++) {
                int idx = (start+length - 1) % elements.length;
                sum += elements[idx];
                set.add(sum);
            }
        }
        
        return set.size();
    }
}