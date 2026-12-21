import java.io.*;
import java.util.*;


public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		int arr[] = new int[N];
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		for(int i=0; i<N; i++) {
			int tmp = Integer.parseInt(st.nextToken());
			arr[i] = tmp;
		}
		Arrays.sort(arr);
		int M = Integer.parseInt(br.readLine());
		st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

		for(int i=0; i<M; i++) {
			int tmp = Integer.parseInt(st.nextToken());
			
			int start = 0;
			int end = N-1;
			boolean f = false;
			while(start <= end) {
				int mid = (start + end) / 2;
				if(tmp == arr[mid]) {
					f = true;
					break;
				} else if(tmp > arr[mid]) {
					start = mid + 1;
				} else {
					end = mid - 1;
				}
			}
			
            sb.append(f ? 1 : 0).append('\n');

		}
      System.out.print(sb);
	}
}
