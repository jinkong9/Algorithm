import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		StringTokenizer st = new StringTokenizer(br.readLine());
		int arr[] = new int[N];
		HashMap<Integer, Integer> map = new HashMap<>();
		for(int i=0; i<N; i++) {
			int tmp = Integer.parseInt(st.nextToken());
			arr[i] = tmp;
			map.put(tmp, map.getOrDefault(tmp, 0) + 1);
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
					start = mid +1;
				} else {
					end = mid - 1;
				}
			}
			if(f) {
				int a = map.get(tmp);
				sb.append(a).append('\n');
			} else {
				sb.append(0).append('\n');
			}
		}
		System.out.println(sb);
	}

}
