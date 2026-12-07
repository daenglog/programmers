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

        Deque<Integer> stack = new ArrayDeque<>();

        int[] top = new int[N];
        for(int i = 0 ; i < N ; i++) {
            top[i] = Integer.parseInt(tmp[i]);
        }
        
        int[] answer = new int[N];

        for(int i = 0 ; i < N ; i++) {
            while(!stack.isEmpty() && top[stack.peekLast()] <= top[i]) {
                stack.pollLast();
            }
            answer[i] = stack.isEmpty() ? 0 : stack.peekLast()+1;
            stack.offerLast(i);
        }

        for(int i = 0 ; i < N - 1 ; i++) 
            System.out.print(answer[i]+" ");
        System.out.print(answer[N-1]);
    }
}