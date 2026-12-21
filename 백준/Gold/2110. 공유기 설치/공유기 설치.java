import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		int arr[] = new int[N];
		
		for(int i=0; i<N; i++) {
			arr[i] = Integer.parseInt(br.readLine());
		}
		
		Arrays.sort(arr);
		
		int start = 1;
		int end = arr[N-1];
		int max = 0;
		
		while(start <= end) {
			int mid = (start + end) / 2;
			
			int cnt = 1;
			int last = arr[0];
			
			for(int i=1; i<N; i++) {
				if(arr[i] - last >= mid) {
					cnt ++;
					last = arr[i];
				}
			}
			
			if(cnt >= M) {
				max = Math.max(max, mid);
				start = mid + 1;
			} else if(cnt < M) {
				end = mid - 1;
			} 
		}
		System.out.println(max);
	}

}
