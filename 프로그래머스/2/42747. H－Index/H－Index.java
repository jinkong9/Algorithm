import java.util.*;

class Solution {
    public int solution(int[] citations) {
        int answer = 0;
        Arrays.sort(citations);
        
        int start = 0;
        int end = citations[citations.length-1];    
        
        while(start <= end) {
            int mid = (start + end) / 2;
            int cnt = 0;
            for(int i : citations) {
                if(i >= mid) cnt ++;
            }
            
            System.out.println(mid + " " + cnt);
            
            if(cnt < mid) {
                end = mid - 1;
            } else {
                answer = Math.max(answer, mid);
                start = mid + 1;
            }
        }
        
        return answer;
    }
}