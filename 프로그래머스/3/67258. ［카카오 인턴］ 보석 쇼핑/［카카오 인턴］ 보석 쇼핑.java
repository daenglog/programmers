import java.util.*;

class Solution {
    public int[] solution(String[] gems) {
        int[] answer = {-1, 100002};
        
        
        HashSet<String> set = new HashSet<>();
        for (String gem : gems) {
            set.add(gem);
        }
        
        int left = 0; int right = 0;
        HashMap<String, Integer> map = new HashMap<>();
        map.put(gems[0], 1);
        
        while (left < gems.length && right < gems.length) {
            if (check(map, set.size())) {  
                if (answer[1] - answer[0] > right - left) {
                    answer[0] = left + 1;
                    answer[1] = right + 1;
                }
                
                map.put(gems[left], map.get(gems[left]) - 1);
                
                if (map.get(gems[left]) == 0) {
                    map.remove(gems[left]);
                }
                
                left++;
            } else {
                right++;
                
                if (right < gems.length)
                    map.put(gems[right], map.getOrDefault(gems[right], 0) + 1);
            }
        }
        
        
        return answer;
    }
    
    boolean check(Map<String, Integer> map, int size) {
        return map.size() == size;
    }
}