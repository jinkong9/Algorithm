import java.util.*;

class Solution {
    public int solution(int[] numbers, int target) {
        int answer = 0;
        Queue<Integer> Q = new ArrayDeque<>();
        Q.offer(numbers[0]);
        Q.offer(numbers[0] * -1);
                
        for(int i=1; i<numbers.length; i++) {
            int a = numbers[i];
            int size = Q.size();
            for(int j=0; j<size; j++) {
                int tmp = Q.poll();
                Q.offer(tmp + a);
                Q.offer(tmp - a);
            }
        }
        
        for(int i : Q) if(i == target) answer ++;
        
        return answer;
    }
}