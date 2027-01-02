import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {
        int answer = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> a-b);
        
        for(int i : scoville) pq.offer(i);
        
        while(!pq.isEmpty()) {
            int a = pq.poll();
            if(a >= K) break;
            if(pq.isEmpty()) return -1;
            
            int b = pq.poll();
            answer ++;
            pq.offer(a + (2 * b));
        }
        return answer;
    }
}