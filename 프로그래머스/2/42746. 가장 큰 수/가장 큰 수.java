import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        String answer = "";
        // 1. 전부 조합해서 그 중 가장 큰 수 찾기.
        // 와 풀이 벽느껴지네...
        // String으로 변경해서 => 람다 함수 자체를 함수 규칙으로 줘버리기
        String[] nums = new String[numbers.length];
        for(int i = 0; i < numbers.length; i++){
            nums[i] = String.valueOf(numbers[i]);
        }
        
        Arrays.sort(nums, (a, b) -> (b + a).compareTo(a + b));
        
        if(nums[0].equals("0")) return "0";
        
        StringBuilder sb = new StringBuilder();
        for(String s : nums) {
            sb.append(s);
        }
        return sb.toString(); 
    }
}