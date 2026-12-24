import java.io.*;
import java.util.*;

public class Main {

	static ArrayList<ArrayList<Integer>> tree = new ArrayList<>();
	static int arr[];
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int N = Integer.parseInt(br.readLine());
		
		for(int i=0; i<N; i++) {
			tree.add(new ArrayList<>());
		}
		
		arr = new int[(int) (Math.pow(2, N) -1)];
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		for(int i=0; i<arr.length; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		build(0, arr.length-1, 0);
		
		for(int i=0; i<N; i++) {
			for(int j=0; j<tree.get(i).size(); j++) {
				System.out.print(tree.get(i).get(j) + " ");
			}
			System.out.println();
		}
	}

	static void build(int start, int end, int depth) {
		if(start > end) return;
		
		int mid = (start + end) / 2;
		
		tree.get(depth).add(arr[mid]);
		
		build(start, mid - 1, depth+1);
		build(mid + 1, end, depth+1);
	}
}
