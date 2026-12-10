import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st;
		
		int T = Integer.parseInt(br.readLine());
		
		
		for(int t = 0; t < T; t++) {
			st = new StringTokenizer(br.readLine());
			int N = Integer.parseInt(st.nextToken());
			int M = Integer.parseInt(st.nextToken());
			
			long r1 = 1;
			long r2 = 1;
			int start = Math.max(M-N, N);
			int rest = Math.min(M-N, N);
			
			for(int i = start + 1; i <= M; i ++) {
				r1 *= i;
			}
			
			for(int i = 1; i <= rest; i++) {
				r2 *= i;
			}
			
			bw.write(r1/r2+"\n");
		}
		
		bw.close();
	}
}
