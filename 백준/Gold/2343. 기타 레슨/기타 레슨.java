import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		int arr[] = new int[N];
		
		st = new StringTokenizer(br.readLine());
		
		int start = 0;
		int end = 0;
		
		for(int i=0; i<N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
			start = Math.max(start, arr[i]);
			end += arr[i];
		}
		
		int min = Integer.MAX_VALUE;
		
		while(start <= end) {
			int mid = (start + end) / 2;
			int cnt = 1;
			int sum = 0;
			
			for(int i=0; i<N; i++) {
				if(sum + arr[i] > mid) {
					cnt ++;
					sum = arr[i];
				} else {
					sum += arr[i];
				}
			}
			
			if(cnt <= M) {
				end = mid - 1;
				min = Math.min(min, mid);
			} else {
				start = mid + 1;
			}
		}
		
		System.out.println(min);
	}

}
