import java.util.*;

class Solution {
    public int solution(int[] citations) {
        int answer = 0;
        Arrays.sort(citations);
        
        for(int i = 1; i <= citations.length; i++){

            if(i <= citations[citations.length - i]) { // 뒤에서부터 i번째가 인용된 횟수가 i 이상이면 ok.
                answer = i;
            }
        }
        return answer;
    }
}