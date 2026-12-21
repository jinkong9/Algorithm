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

		for (int i = 0; i < N; i++) {
			int tmp = Integer.parseInt(st.nextToken());
			arr[i] = tmp;
		}
		Arrays.sort(arr);
		
		int start = 0;
		int end = arr[N-1];
		int max = 0;
		while(start <= end) {
			int mid = (start + end) / 2;
			long sum = 0;
			
			for(int i : arr) {
				if(i >= mid) sum += (i - mid);
			}
			if(sum >= M) {
				max = Math.max(max, mid);
				start = mid + 1;
			} else {
				end = mid - 1;
			}
			// System.out.println(sum + " " + start + " " + end + " " + mid);
		}
		
		System.out.println(max);
	}

}
