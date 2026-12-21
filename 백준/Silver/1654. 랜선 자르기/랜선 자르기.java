import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		long arr[] = new long[N];
		
		for(int i=0; i<N; i++) {
			long tmp = Long.parseLong(br.readLine());
			arr[i] = tmp;
		}
		
		Arrays.sort(arr);
		long max = 0;
		long start = 1;
		long end = arr[N-1];
		
		while(start <= end) {
			long mid = (start + end) / 2;
			long sum = 0;
			
			for(long i : arr) {
				sum += i / mid;
			}
			
			if(sum >= K) {
				start = mid + 1;
				max = Math.max(max, mid);
			} else {
				end = mid - 1;
			}
		}
		System.out.println(max);
	}

}
