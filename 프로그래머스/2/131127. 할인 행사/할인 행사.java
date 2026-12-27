import java.util.*;

class Solution {
    public int solution(String[] want, int[] number, String[] discount) {
        int answer = 0;
        
        Map<String, Integer> want_map = new HashMap<>();
        
        for(int i=0; i<want.length; i++) {
            want_map.put(want[i], number[i]);
        }
        
        for(int i=0; i<= discount.length - 10; i++) {
            Map<String, Integer> tar = new HashMap<>();
            
            for(int j=i; j< i + 10; j++) {
                tar.put(discount[j], tar.getOrDefault(discount[j], 0) + 1);
            }
         
            if(want_map.equals(tar)) {
                answer ++;
            }
        }
        
        return answer;
    }
}