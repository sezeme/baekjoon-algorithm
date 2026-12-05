import java.util.*;

class Solution {
    public int solution(int[] citations) {
        int answer = 0;
        Arrays.sort(citations);
        
        for(int i = 1; i <= citations.length; i++){

            if(i <= citations[citations.length - i]) { 
                // 뒤에서부터 i번째가 인용된 횟수가 i 이상이면 ok.
                // 조건이 참일 때마다 answer를 덮어쓴다. 그래서 마지막으로 참이었던 i가 답이 된다.
                answer = i;
            }
        }
        return answer;
    }
}