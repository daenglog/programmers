class Solution {
    public int solution(int n, int[] stations, int w) {
        int answer = 0;
        int next = 1;
        int coverage = 2 * w + 1;

        for (int station : stations) {
            // 현재 기지국의 전파가 닿기 전까지의 빈 구간
            int gap = (station - w) - next;

            if (gap > 0) {
                answer += (gap + coverage - 1) / coverage;
            }

            next = station + w + 1;
        }

        // 마지막 기지국 뒤에 남은 빈 구간
        if (next <= n) {
            int gap = n - next + 1;
            answer += (gap + coverage - 1) / coverage;
        }

        return answer;
    }
}