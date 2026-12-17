import java.util.*;
class Solution {
    public int[] solution(String[] gems) {
        int[] result = {-1, gems.length};
        HashSet<String> set = new HashSet<>();
        
        for (String gem : gems) {
            set.add(gem);
        }
        
        int left = 0; int right = 0;
        HashMap<String, Integer> map = new HashMap<>();
        for (; right < gems.length ; right++) {
            map.put(gems[right], map.getOrDefault(gems[right], 0) + 1);
            
            if (map.size() == set.size()) {
                while(map.get(gems[left]) > 1) {
                    map.put(gems[left], map.get(gems[left]) - 1);
                    left++;
                }
                
                if(result[1] - result[0] > right - left) {
                    result[0] = left;
                    result[1] = right;
                }
            }
        }
        
        result[0]++;
        result[1]++;
        
        return result;
    }
}