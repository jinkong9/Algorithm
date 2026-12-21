import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		StringTokenizer st = new StringTokenizer(br.readLine());
		int M = Integer.parseInt(br.readLine());
		
		int arr[] = new int[N];
		
		for(int i=0; i<N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
      
		Arrays.sort(arr);

		int start = 0;
		int end = arr[N-1];
		int max = 0;
		
		while(start <= end) {
			int mid = (start + end) / 2;
			int sum = 0;
			
			for(int i : arr) {
				if(i <= mid) sum += i;
				else sum += mid;
			}
			
			if(sum > M) {
				end = mid - 1;
			} else {
				start = mid + 1;
				max = Math.max(max, mid);
			}
		}
		
		System.out.println(max);
	}

}
