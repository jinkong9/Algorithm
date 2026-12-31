class Solution {
    static boolean v[];
    static int N, K, arr[][], ans;
    
    public int solution(int k, int[][] dungeons) {
        ans = -1;
        N = dungeons.length;
        K = k;
        v = new boolean[N];
        
        arr = new int[N][2];
        
        for(int i=0; i<N; i++) arr[i] = dungeons[i].clone();
        
        perm(0, new int[N]);
        return ans;
    }
    
    static void func(int sel[], int cnt) {
        int tmp = K;
        for(int i=0; i<sel.length; i++) {
            int idx = sel[i];
            int min = arr[idx][0];
            int need = arr[idx][1];
            
            if(tmp >= min) {
                tmp -= need;
                cnt ++;
            } else {
              continue;  
            }
        }
        ans = Math.max(ans, cnt);
    }
    
    static void perm(int idx, int sel[]) {
        if(idx == N) {
            func(sel, 0);
            return;
        }
        
        for(int i=0; i<N; i++) {
            if(!v[i]) {
                v[i] = true;
                sel[idx] = i;
                perm(idx +1, sel);
                v[i] = false;
            }
        }
    }
}