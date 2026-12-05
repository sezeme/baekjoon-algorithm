import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {
        int answer = 0;
        /*
        scoville의 길이는 2 이상 1,000,000 이하입니다.
        K는 0 이상 1,000,000,000 이하입니다.
        scoville의 원소는 각각 0 이상 1,000,000 이하입니다.
        모든 음식의 스코빌 지수를 K 이상으로 만들 수 없는 경우에는 -1을 return 합니다.
        */
        
        // 주어진 논리를 분석해보자 => 근데 이번 문제의 경우는 내가 생각하는게 답이넹,,!?
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int s : scoville) pq.offer(s);
        
        int count = 0;
        // 섞는 반복은 최대 n − 1번입니다.
        // 반복 한 번의 비용은 poll 2번과 offer 1번, 즉 3 × O(log n)입니다.
        while(!pq.isEmpty()) {
            int num1 = pq.poll();
            
            if(num1 >= K) {
                return count;
            }
            
            if(pq.isEmpty()) {
                return -1;
            }
            
            int num2 = pq.poll();
            pq.offer(num1 + num2*2);
            count++;
        }
        
        return -1;
    }
}