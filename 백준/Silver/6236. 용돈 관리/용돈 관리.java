import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		int arr[] = new int[N];
		
		int start = 0;
		int end = 0;
		
		for(int i=0; i<N; i++) {
			int a = Integer.parseInt(br.readLine());
			arr[i] = a;
			start = Math.max(start, a);
			end += a;
		}
		
		
		int min = Integer.MAX_VALUE;
		
		while(start <= end) {
			int mid = (start + end) / 2;
			int cnt = 1;
			int tmp = mid - arr[0];
			
			for(int i=1; i<N; i++) {
				if(arr[i] <= tmp) {
					tmp -= arr[i];
				} else {
					cnt ++;
					tmp = mid;
					tmp -= arr[i];
				}
			}
			
			if(cnt <= M) {
				min = Math.min(min, mid);
				end = mid -1;
			} else {
				start = mid + 1;
			}
		}
		
		System.out.println(min);
	}
}
