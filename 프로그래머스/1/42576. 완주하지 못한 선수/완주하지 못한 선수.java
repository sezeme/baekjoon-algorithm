import java.util.*;

class Solution {
    public String solution(String[] participants, String[] completions) {
        String answer = "";
        HashMap<String,Integer> countParticipant = new HashMap<>();
        for(String participant : participants) countParticipant.merge(participant, 1, Integer::sum);
        for(String completion : completions) countParticipant.merge(completion, 1, (a, b) -> a - b);
        for(String key: countParticipant.keySet()) {
            if(countParticipant.get(key) != 0) {
                answer = key;
                break;
            }
        }
        return answer;
    }
}