import java.io.*;
import java.util.*;

public class Main {
    static class Point {
        int r,c;
        Point(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }
    static int dr[] = {-1,1,0,0};
    static int dc[] = {0,0,-1,1};
    static boolean v[][];
    static int N,M, arr[][], ans;
    static ArrayList<int[]> vir;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        ans = Integer.MAX_VALUE;

        arr = new int[N][N];
        vir = new ArrayList<int []>();
        int idx = 0;

        for(int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<N; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
                if(arr[i][j] == 2) {
                    vir.add(new int[]{i,j});
                    arr[i][j] = 0;
                    idx ++;
                }
            }
        }

        comb(0, new int[M][2], 0);
        if(ans == Integer.MAX_VALUE) System.out.println(-1);
        else System.out.println(ans);
    }

    static void comb(int start, int sel[][], int idx) {
        if(idx == M) {
            //for(int i=0; i<sel.length; i++) System.out.println(Arrays.toString(sel[i]));
            //System.out.println("end");
            bfs(sel);
            return;
        }

        for(int i=start; i<vir.size(); i++) {
            sel[idx][0] = vir.get(i)[0];
            sel[idx][1] = vir.get(i)[1];
            comb(i +1, sel, idx +1);
        }
    }

    static void bfs(int sel[][]) {
        Queue<Point> Q = new ArrayDeque<>();
        v = new boolean[N][N];
        for(int i=0; i<sel.length; i++) {
            Q.offer(new Point(sel[i][0], sel[i][1]));
            v[sel[i][0]][sel[i][1]] = true;
        }
        int cnt = -1;

        while(!Q.isEmpty()) {
            int size = Q.size();
            for(int x = 0; x<size; x++) {
                Point p = Q.poll();
                for(int i=0; i<4; i++) {
                    int nr = p.r + dr[i];
                    int nc = p.c + dc[i];

                    if(nr < 0 || nr >= N || nc < 0 || nc >= N) continue;
                    if(v[nr][nc]) continue;
                    if(arr[nr][nc] == 1) continue;

                    Q.offer(new Point(nr,nc));
                    v[nr][nc] = true;
                }
            }
            cnt ++;
        }
        for(int i =0; i < N; i++){
            for(int j = 0; j < N; j++){
                if(!v[i][j] && arr[i][j] == 0) return;
            }
        }
        ans = Math.min(cnt,ans);
    }
}
