class Solution {
    public int solution(String s) {
        int answer = 0;

        for (int i = 0 ; i < s.length() ; i++) {
            answer = Math.max(answer, expand(s, i, i));      // 홀수 길이
            answer = Math.max(answer, expand(s, i, i + 1));  // 짝수 길이
        }
        
        return answer;
    }
    
    int expand(String s, int left, int right) {
        int maxLength = 0;
        
        while (left >= 0 && right < s.length()
              && s.charAt(left) == s.charAt(right)) {
            maxLength = Math.max(maxLength, right - left + 1);

            left--;
            right++;
        }
        
        return maxLength;
    }
}