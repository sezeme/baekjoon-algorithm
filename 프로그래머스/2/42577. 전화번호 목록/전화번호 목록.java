import java.util.*;

class Solution {
    public boolean solution(String[] phone_book) {
        // B의 접두어들(앞 1글자, 앞 2글자, …)을 전부 만들어 봤을 때, 그중 하나가 전화번호부에 있는 번호와 똑같은가?
        // A가 나머지의 접두어인지 검사 => B의 접두어들이 나머지와 같은지 검사.
        Set<String> numbers = new HashSet<>(Arrays.asList(phone_book));
        for(String number : numbers) {
            for(int i = 0; i < number.length(); i++){
                if(numbers.contains(number.substring(0, i))){
                    return false;
                }
            }
        }
        return true;
    }
}