import java.util.*;
class Solution {
    public int[] solution(int[] fees, String[] records) {
        Deque<String[]> deque = new ArrayDeque<>();
        
        HashMap<String, Integer> map = new HashMap<>();
        
        for(String record : records) {
            String[] tmp = record.split(" ");
            
            String[] tm = tmp[0].split(":");
            int time = Integer.parseInt(tm[0]) * 60 + Integer.parseInt(tm[1]);
            
            if (tmp[2].equals("IN")) {
                deque.offerLast(new String[]{tmp[1], time+""});
                if (!map.containsKey(tmp[1]))
                    map.put(tmp[1], 0);
            } else {
                while (true) {
                    String[] poll = deque.pollFirst();
                    
                    if (poll[0].equals(tmp[1])) {
                        map.put(tmp[1], map.get(tmp[1]) + time - Integer.parseInt(poll[1]));
                        break;
                    } else {
                        deque.offerLast(poll);
                    }
                }
            }
        }
        
        int max = 23*60+59;
        while(!deque.isEmpty()) {
            String[] poll = deque.pollFirst();
            map.put(poll[0], map.get(poll[0]) + max - Integer.parseInt(poll[1]));
        }
      
        ArrayList<String> key = new ArrayList<>(map.keySet());
        
        Collections.sort(key);
        
        int[] answer = new int[key.size()];
        
        for (int i = 0 ; i < key.size() ; i++) {
            String k = key.get(i);
            
            if (map.get(k) <= fees[0])
                answer[i] = fees[1];
            else
                answer[i] = fees[1] + ((map.get(k) - fees[0]) / fees[2] + ((map.get(k) - fees[0]) % fees[2] != 0 ? 1: 0 )) * fees[3];
        }
        
        
        return answer;
    }
}