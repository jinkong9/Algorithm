import java.io.*;
import java.util.*;

public class Main {
	static int N, M;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		long[] arr = new long[N];
		
		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			arr[i] = Long.parseLong(st.nextToken());
		}
		Arrays.sort(arr);

		long start = 1;
		long end = arr[N-1] * M;

		long min = Long.MAX_VALUE;
		
		while(start <= end) {
			long mid = start + (end - start) / 2;
			long cnt = 0;
			
			for(int i=0; i<N; i++) {
				cnt += (mid / arr[i]);
				if(cnt >= M) break;
			}
			
			if(cnt >= M) {
				end = mid -1;
				min = Math.min(min, mid);
			} else {
				start = mid + 1;
			}
		}
		System.out.println(min);
	}

}
