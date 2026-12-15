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
    
        String[] tmp = br.readLine().split(" ");
        int N = Integer.parseInt(tmp[0]);
        int S = Integer.parseInt(tmp[1]);

        tmp = br.readLine().split(" ");

        int[] arr = new int[N];
        for (int i = 0 ; i < N ; i++) {
            arr[i] = Integer.parseInt(tmp[i]);
        }

        int left = 0; int result = 100001;
        int sum = 0;
        for(int right = 0 ; right < N ; right++) {
            sum += arr[right];

            while (sum >= S) {
                result = Math.min(result, right - left+1);
                sum -= arr[left];
                left++;
            }
        }

        System.out.println(result == 100001 ? 0 : result);
    }
}