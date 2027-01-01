import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 0;
        int arr[] = new int[priorities.length];
        arr = priorities.clone();
        
        Queue<int []> Q = new ArrayDeque<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b-a);
        for(int i =0; i<arr.length; i++) {
            Q.offer(new int[]{i, arr[i]});
            pq.offer(arr[i]);
        }
        
        while(!Q.isEmpty()) {
            int tmp[] = Q.poll();
            
            if(tmp[1] == pq.peek()) {
                pq.poll();
                answer ++;
                
                if(tmp[0] == location) {
                    break;
                }
            } else {
                Q.offer(tmp);
            }
        }
        
        return answer;
    }
}