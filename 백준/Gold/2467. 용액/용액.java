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
        String[] stmp = br.readLine().split(" ");

        int[] data = new int[N];

        for (int i = 0 ; i < N ; i++)
            data[i] = Integer.parseInt(stmp[i]);

        int left = 0 ; int right = N - 1;
        long sum = Long.MAX_VALUE; int[] result = new int[2];
        while (left < right) {
            long tmp = (long) (data[left] + data[right]);

            if (tmp == 0) {
                result[0] = data[left];
                result[1] = data[right];
                break;
            }

            if (Math.abs(sum) > Math.abs(tmp)) {
                sum = tmp;
                result[0] = data[left];
                result[1] = data[right];
            }
            
            if (tmp < 0) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println(result[0]+" "+result[1]);
    }
}