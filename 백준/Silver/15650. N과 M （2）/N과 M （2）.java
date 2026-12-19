import java.util.*;
import java.io.*;

public class Main {
	
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	static StringTokenizer st;
	
	static int N, M;
	static boolean[] visited;
	static int[] arr;
	
	public static void main(String[] args) throws IOException {
		st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		
		visited = new boolean[N+1];
		arr = new int[M];
		
		backtrack(0, 1);
		
		bw.close();
	}
	
	static void backtrack(int depth, int start) throws IOException {
		if(depth == M) {
			for(int i : arr) {
				bw.write(i + " ");
			}
			bw.write("\n");
			return;
		}
		
		for(int i = start; i <= N; i++) {
			if(!visited[i]) {
				visited[i] = true;
				arr[depth] = i;
				
				backtrack(depth+1, i + 1);
				
				visited[i] = false;
			}
		}
	}

}
