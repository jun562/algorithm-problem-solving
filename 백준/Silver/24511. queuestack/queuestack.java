import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st;
		
		int N = Integer.parseInt(br.readLine());
		int[] q = new int[N];
		
		st= new StringTokenizer(br.readLine());
		for(int i = 0; i < N; i++) {
			q[i] = Integer.parseInt(st.nextToken());
		}
		
		Deque<Integer> dq = new ArrayDeque<>();
		
		st= new StringTokenizer(br.readLine());
		for(int i = 0; i < N; i++) {
			int t = Integer.parseInt(st.nextToken());
			if(q[i] == 0) {
				dq.offerLast(t);
			}
		}
		int M = Integer.parseInt(br.readLine());
		
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < M; i++) {
			dq.offerFirst(Integer.parseInt(st.nextToken()));
			bw.write(dq.pollLast() + " ");
		}
		
		bw.close();
		
		
	}
}
