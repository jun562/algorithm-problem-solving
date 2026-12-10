import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st;
		
		int T = Integer.parseInt(br.readLine());
		int[] num = new int[T];
		
		if (T == 1) {
			int t = Integer.parseInt(br.readLine());
			bw.write(t*t + "");
			bw.close();
			return;
		}
		
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < T; i ++) {
			num[i] = Integer.parseInt(st.nextToken());
		}
		
		Arrays.sort(num);
		
		bw.write(num[0] * num[T-1] + "");
		
		bw.close();
	}
}
