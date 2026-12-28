import java.util.*;

class Solution {
    public int solution(String[][] clothes) {
        int answer = 1;
        Map<String, Integer> map = new HashMap<>();
        for(int i=0; i<clothes.length; i++) {
            String s = clothes[i][1];
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        
        ArrayList<Integer> list = new ArrayList<>(map.values());
        
        for(int i=0; i<list.size(); i++) {
            int a = list.get(i);
            answer *= (a + 1);
        }
        
        return answer -1;
    }
}