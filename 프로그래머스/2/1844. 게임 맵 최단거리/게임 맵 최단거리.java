import java.util.*;

class Solution {
    static int N,M, arr[][], ans;
    static int dr[] = {-1,1,0,0};
    static int dc[] = {0,0,-1,1};
    static class Point {
        int r,c,t;
        Point(int r, int c, int t) {
            this.r = r;
            this.c = c;
            this.t = t;
        }
    }
    public int solution(int[][] maps) {
        ans = Integer.MAX_VALUE;
        N = maps.length;
        M = maps[0].length;
        arr = new int[maps.length][maps[0].length];
        
        for(int i=0; i<N; i++) arr[i] = maps[i].clone();
        
        bfs();
        if(ans == Integer.MAX_VALUE) ans = -1;
        else ans += 1;
        return ans;
    }
    
    static void bfs() {
        Queue<Point> Q = new ArrayDeque<>();
        boolean v[][] = new boolean[N][M];
        Q.offer(new Point(0,0,0));
        v[0][0] = true;
        
        while(!Q.isEmpty()) {
            Point p = Q.poll();
            
            if(p.r == N-1 && p.c == M-1) ans = Math.min(ans, p.t);
            
            for(int i=0; i<4; i++) {
                int nr = p.r + dr[i];
                int nc = p.c + dc[i];
                
                if(nr < 0 || nr >= N || nc < 0 || nc >=M) continue;
                if(v[nr][nc]) continue;
                if(arr[nr][nc] == 0) continue;
                
                v[nr][nc] = true;
                Q.offer(new Point(nr,nc,p.t + 1));
            }
        }
    }
}