import java.util.*;

class Solution {
    int dx[] = new int[]{0, 0, 1, -1}; //상하
    int dy[] = new int[]{1, -1, 0, 0}; //좌우
    int[][] visited;
    
    public int solution(int[][] maps) {
        int answer = 0;
        visited = new int[maps.length][maps[0].length];
        for(int i = 0; i < maps.length; i++){
            Arrays.fill(visited[i], -1);
        }
        
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0, 0});
        visited[0][0] = 1;
        
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            for(int i = 0; i < 4; i++){
                int nx = cur[0] + dx[i];
                int ny = cur[1] + dy[i];
                if(nx < 0 || ny < 0 || nx >= maps.length || ny >= maps[0].length) {
                    continue;
                }
                if(maps[nx][ny] == 0 || visited[nx][ny] != -1) {
                    continue;
                }
                
                
                visited[nx][ny] = visited[cur[0]][cur[1]] + 1;
                q.offer(new int[]{nx, ny});
            }
        }
        
        return visited[maps.length-1][maps[0].length-1];
    }
}