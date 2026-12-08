import java.util.*;
class Solution {
    public int solution(String[] want, int[] number, String[] discount) {
        int answer = 0;
        
        HashMap<String, Integer> map = new HashMap<>();
        
        for(int i = 0 ; i < want.length ; i++) {
            map.put(want[i], number[i]);
        }
        
        HashMap<String, Integer> tmp = new HashMap<>();
            
        for(int idx = 0 ; idx < 9 ; idx++) {
            tmp.put(discount[idx], tmp.getOrDefault(discount[idx], 0) + 1);
        }
        
        for (int i = 0 ; i <= discount.length - 10 ; i++) {
            tmp.put(discount[i+9], tmp.getOrDefault(discount[i+9], 0) + 1);
            
            if (check(map, tmp)) {
                answer++;
            }
            
            tmp.put(discount[i], tmp.get(discount[i]) - 1);
        }
        
        return answer;
    }
    
    boolean check(HashMap<String, Integer> map, HashMap<String, Integer> tmp) {
        boolean flag = true;
        
        for(String key : map.keySet()) {
            
            if(!tmp.containsKey(key)) {
                flag = false;
                break;
            }
            
            if (map.get(key) > tmp.get(key)) {
                flag = false;
                break;
            }
        }
        
        
        return flag;
    }
}