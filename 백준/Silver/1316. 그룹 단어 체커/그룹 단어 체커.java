import java.io.*;

public class Main {

public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		int ans = 0;
		for(int i=0; i<N; i++) {
			boolean v[] = new boolean[26];
			String s = br.readLine();
			char tmp = s.charAt(0);
			boolean f = false;
			v[tmp-97] = true;
			for(int j=1; j<s.length(); j++) {
				char c = s.charAt(j);
				if(c != tmp && v[c-97]) {
					f = true;
				} else {
					v[c-97] = true;
				}
				tmp = c;
			}
			if(!f) {
				ans ++;
			}
		}
		System.out.println(ans);
	}

}
