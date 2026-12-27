class Solution {
    // System.out.println();
    public int solution(int[] diffs, int[] times, long limit) {
        int answer = Integer.MAX_VALUE;
        int start = 1;
        int end = 0;
        
        for(int i=0; i<diffs.length; i++) {
            end = Math.max(end, diffs[i]);
        }
        
        while(start <= end) {
            int mid = (start + end) / 2;
            long sum = times[0];
            
            for(int i=1; i<diffs.length; i++) {
                long prev = times[i-1];
                int tmp = diffs[i];
                if(tmp <= mid) {
                    sum += times[i];
                } else {
                    long a = tmp - mid;
                    sum += (prev + times[i]) * a;
                    sum += times[i];
                }
            }
            
            if(sum > limit) {
                start = mid + 1;
            } else {
                end = mid - 1;
                answer = Math.min(answer, mid);
            }
        }
        return answer;
    }
}