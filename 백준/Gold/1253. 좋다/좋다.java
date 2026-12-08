import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws IOException {
        Solution sol = new Solution();
        sol.solution();
    }
}
class Solution {
    void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());

        if (N < 3) {
            System.out.println(0);
            return;
        }
        
        String[] tmp = br.readLine().split(" ");

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0 ; i < N ; i++) {
            int key = Integer.parseInt(tmp[i]);
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        int answer = 0;
        for(int i = 0 ; i < N ; i++) {
            int key = Integer.parseInt(tmp[i]);

            map.put(key, map.get(key) - 1);
            answer += check(key, map) ? 1 : 0;
            map.put(key, map.get(key) + 1);
        }

        System.out.println(answer);
    }

    boolean check(int now, HashMap<Integer, Integer> map) {
        boolean res = false;
        
        for (int key : map.keySet()) {
            if (now >= 0 && key > now) continue;
            if (now < 0 && key < now) continue;


            int ops = now - key;

            if (map.containsKey(ops)) {
                if (ops == key) {
                    if (map.get(key) > 1) {
                        res = true;
                        break;
                    }
                } else {
                    if (map.get(key) > 0 && map.get(ops) > 0) {
                        res = true;
                        break;
                    } 
                }
            }
        }

        return res;
    }
    
}