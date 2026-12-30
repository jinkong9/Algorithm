import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());

		for (int tc = 0; tc < T; tc++) {
			String p = br.readLine();
			int N = Integer.parseInt(br.readLine());
			String s = br.readLine();
			boolean rev = false;
			String com[] = p.split("");
			if (s.length() == 2) {
				boolean ff = false;
				for (String tmp : com) {
					if (tmp.equals("D")) {
						System.out.println("error");
						ff = true;
						break;
					}
				}
				if (!ff)
					System.out.println("[]");
				continue;
			}
			s = s.substring(1, s.length() - 1);
			String s_arr[] = s.split(",");
			Deque<Integer> Q = new ArrayDeque<>();

			for (int i = 0; i < s_arr.length; i++) {
				int tmp = Integer.parseInt(s_arr[i]);
				Q.offer(tmp);
			}

			boolean f = false;

			for (int i = 0; i < com.length; i++) {
				if (com[i].equals("R")) {
					rev = !rev;
				} else {
					if (Q.size() < 1) {
						f = true;
						break;
					} else {
						if(!rev) Q.pollFirst();
						else Q.pollLast();
					}
				}
			}

			StringBuilder sb = new StringBuilder();

			if (f) {
				System.out.println("error");
			} else {
				sb.append("[");
				while(!Q.isEmpty()) {
					if(!rev) {
						sb.append(Q.pollFirst());
					} else {
						sb.append(Q.pollLast());
					}
					
					if(!Q.isEmpty()) sb.append(",");
				}
				sb.append("]");
				System.out.println(sb);
			}
		}
	}

}
