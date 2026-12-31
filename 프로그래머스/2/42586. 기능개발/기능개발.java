import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        Queue<Integer> Q = new ArrayDeque<>();
        
        for(int i=0; i<speeds.length; i++) {
            int a = (100 - progresses[i]) / speeds[i];
            int b = (100 - progresses[i]) % speeds[i];
            
            if(b > 0) a ++;
            Q.offer(a);
        }
        
        int prev = Q.poll();
        int cnt = 1;
        ArrayList<Integer> list = new ArrayList<>();
        
        int tmp_idx = 0;
        
        while(!Q.isEmpty()) {
            tmp_idx ++;
            int tmp = Q.peek();
            if(tmp > prev) {
                list.add(cnt);
                cnt = 1;
                prev = tmp;
                if(tmp_idx == speeds.length -1) {
                    list.add(cnt);
                }
            } else {
                cnt ++;
                if(tmp_idx == speeds.length -1) {
                    list.add(cnt);
                }
            }
            Q.poll();
        }
        
        int[] answer = new int[list.size()];
        int idx = 0;
        
        for(int i : list) {
            answer[idx] = i;
            idx ++;
        }
        
        return answer;
    }
}