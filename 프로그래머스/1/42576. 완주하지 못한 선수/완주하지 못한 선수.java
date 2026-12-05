import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        HashMap<String,Integer> countParticipant = new HashMap<>();
        for(String player : participant) countParticipant.merge(player, 1, Integer::sum);
        for(String player : completion) countParticipant.merge(player, 1, (a, b) -> a - b);
        for(String key: countParticipant.keySet()) {
            if(countParticipant.get(key) != 0) {
                answer = key;
                break;
            }
        }
        return answer;
    }
}