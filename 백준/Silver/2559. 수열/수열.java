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
		for(int i=0; i<arr.length; i++) arr[i] = Integer.parseInt(st.nextToken());
		
		int sum[] = new int[N+1];
		
		for(int i=0; i<N; i++) {
			sum[i+1] = sum[i] + arr[i];
		}
		
		int max = Integer.MIN_VALUE;
		for(int i=M; i<=N; i++) {
			max = Math.max(max, sum[i] - sum[i-M]);
		}
		
		System.out.println(max);
	}

}
