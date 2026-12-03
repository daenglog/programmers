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
        int play = Integer.parseInt(br.readLine());

        for(int p = 0 ; p < play ; p++) {
            String W = br.readLine();
            int K = Integer.parseInt(br.readLine());
            
            if (K == 1) {
                System.out.println("1 1");
                continue;
            }
            
            HashMap<Character, ArrayList<Integer>> map = new HashMap<>();
            
            for(int i = 0 ; i < W.length() ; i++) {
                char nowW = W.charAt(i);

                ArrayList<Integer> list = map.getOrDefault(nowW, new ArrayList<>());
                list.add(i);

                map.put(nowW, list);
            }

            for (char key : map.keySet()) {
                ArrayList<Integer> list = map.get(key);
                Collections.sort(list);
                map.put(key, list);
            }

            int min = Integer.MAX_VALUE;
            int max = 0;
            for (char key : map.keySet()) {
                ArrayList<Integer> list = map.get(key);

                for(int i = 0 ; i <= list.size()-K ; i++) {
                    min = Math.min(min, list.get(i+K-1) - list.get(i) + 1);
                    max = Math.max(max, list.get(i+K-1) - list.get(i) + 1);
                }
            }

            if (min == Integer.MAX_VALUE) {
                System.out.println(-1);
                continue;
            }

            System.out.println(min + " " + max);
        }
    }
}