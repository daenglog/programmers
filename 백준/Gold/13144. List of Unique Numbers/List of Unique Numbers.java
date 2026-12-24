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
        String[] tmp = br.readLine().split(" ");
        
        int[] arr = new int[N];

        for (int i = 0 ; i < N ; i++) {
            arr[i] = Integer.parseInt(tmp[i]);
        }

        long answer = 0;
        int right = 0;
        HashSet<Integer> set = new HashSet<>();
        
        for (int left = 0; left < N; left++) {
            while (right < N && !set.contains(arr[right])) {
                set.add(arr[right]);
                right++;
            }
        
            answer += right - left;
        
            set.remove(arr[left]);
        }
        
        System.out.println(answer);
    }
}