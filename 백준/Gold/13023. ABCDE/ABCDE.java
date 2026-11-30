import java.io.*;
import java.util.*;

public class Main {
    static int N,M;
    static boolean flag, v[];
    static ArrayList<Integer>[] arr;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        flag = false;

        arr = new ArrayList[N];
        for(int i = 0; i < N; i++){
            arr[i] = new ArrayList<>();
        }

        for(int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            arr[a].add(b);
            arr[b].add(a);
        }

        for(int i = 0; i < N; i++){
            v = new boolean[N];
            v[i] = true;
            dfs(i, 0);
            if(flag){
                System.out.println(1);
                return;
            }
        }

        System.out.println(0);
    }

    static void dfs(int start, int count){
        if(flag) return;
        if(count >= 4) {
            flag = true;
            return;
        }
        for(int i : arr[start]){
            if(!v[i]) {
                v[i] = true;
                dfs(i, count + 1);
                v[i] = false;
            }
        }
    }
}
