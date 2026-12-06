import java.util.*;
import java.lang.*;

class Solution {
    public int solution(int N, int[][] road, int K) {
        int answer = 0;
        
        List<List<int[]>> graph = new ArrayList<>();
        for(int i = 0; i < N; i++) graph.add(new ArrayList<>());
        for(int[] e : road) {
            graph.get(e[0] - 1).add(new int[]{e[1] - 1,e[2]});
            graph.get(e[1] - 1).add(new int[]{e[0] - 1,e[2]});
        }
        
        int[] dist = new int[N];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{0, 0});
        
        while(!pq.isEmpty()) {
            int[] curr = pq.poll();
            int node = curr[0], d = curr[1];
            if(d > dist[node]) continue; // 다른 경로로 쓰여진 값이 더 최솟값인 경우
            for(int[] edge : graph.get(node)) {
                int next = edge[0], cost = edge[1];
                if(dist[node] + cost < dist[next]) {
                    dist[next] = dist[node] + cost;
                    pq.offer(new int[]{next, dist[next]});
                }
            }
        }
        
        for(int time : dist){
            if(time <= K) answer++;
        }
        
        return answer;
    }
}