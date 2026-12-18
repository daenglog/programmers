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

        String str = br.readLine();
        String bomb = br.readLine();

        str = changeStr(str, bomb);

        System.out.println(str.isEmpty()?"FRULA":str);
    }

    String changeStr(String str, String bomb) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0 ; i < str.length() ; i++) {
            sb.append(str.charAt(i));

            if (sb.length() >= bomb.length()) {
                int start = sb.length() - bomb.length();
                boolean match = true;
            
                for (int j = 0; j < bomb.length(); j++) {
                    if (sb.charAt(start + j) != bomb.charAt(j)) {
                        match = false;
                        break;
                    }
                }
            
                if (match) {
                    sb.setLength(start);
                }
            }
        }
        
        return sb.toString();
    }
}