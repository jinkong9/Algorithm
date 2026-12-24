import java.io.*;
import java.util.*;

public class Main {

	static class Node {
		char val;
		Node left;
		Node right;
		Node(char val) {
			this.val = val;
			this.left = null;
			this.right = null;
		}
	}
	
	static Node[] tree;
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		tree = new Node[N+1];
		
		for(int i=0; i<N; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			char a = st.nextToken().charAt(0);
			char b = st.nextToken().charAt(0);
			char c = st.nextToken().charAt(0);
			
			if(tree[a - 'A'] == null) {
				tree[a - 'A'] = new Node(a);
			}
			
			if(b != '.') {
				tree[b - 'A'] = new Node(b);
				tree[a - 'A'].left = tree[b - 'A'];
			}
			
			if(c != '.') {
				tree[c - 'A'] = new Node(c);
				tree[a - 'A'].right = tree[c - 'A'];
			}
		}
		
		preorder(tree[0]);
		System.out.println();
		
		inorder(tree[0]);
		System.out.println();
		
		postorder(tree[0]);
		System.out.println();
	}
	
	static void preorder(Node node) {
		if(node == null) return;
		
		System.out.print(node.val);
		preorder(node.left);
		preorder(node.right);
	}
	
	static void inorder(Node node) {
		if(node == null) return;
		
		inorder(node.left);
		System.out.print(node.val);
		inorder(node.right);
	}
	
	static void postorder(Node node) {
		if(node == null) return;
		
		postorder(node.left);
		postorder(node.right);
		System.out.print(node.val);
	}

}
