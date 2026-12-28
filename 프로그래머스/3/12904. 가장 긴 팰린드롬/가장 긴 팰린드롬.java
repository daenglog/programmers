class Solution {
    public int solution(String s) {
        int answer = 0;

        char[] arr = s.toCharArray();
        
        for (int i = 0 ; i < arr.length ; i++) {
            answer = Math.max(answer, pelindrom(arr, i));
        }
        
        return answer;
    }
    
    int pelindrom(char[] arr, int idx) {
        // 짝수개
        int even = 0;
        for (int i = 0 ; idx-i>=0 && idx+1+i < arr.length ; i++) {
            if (arr[idx-i] == arr[idx+1+i]) {
                even += 2;
            } else {
                break;
            }
        }
        
        // 홀수개
        int odd = 1;
        for (int i = 1 ; idx-i>=0 && idx+i < arr.length ; i++) {
            if (arr[idx-i] == arr[idx+i]) {
                odd += 2;
            } else {
                break;
            }
        }
        
        return Math.max(even, odd);
    }
}