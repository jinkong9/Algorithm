import java.util.*;

class Solution {
    public int solution(int[] topping) {
        int answer = 0;
        int idx = 1;
        
        Map<Integer, Integer> map = new HashMap<>();
        
        for(int i=0; i<topping.length; i++) {
            map.put(topping[i], map.getOrDefault(topping[i], 0) + 1);            
        }
        
        Set<Integer> set = new HashSet<>();
        
        for(int i=0; i<topping.length; i++) {
            int tmp = topping[i];
            set.add(tmp);
            map.put(tmp, map.get(tmp) - 1);
            
            if(map.get(tmp) == 0) map.remove(tmp);
            
            if(set.size() == map.size()) answer ++;
        }
        
        return answer;
    }
}