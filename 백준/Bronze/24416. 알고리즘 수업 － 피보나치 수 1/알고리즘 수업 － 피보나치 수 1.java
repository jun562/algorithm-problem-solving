import java.util.*;
import java.io.*;

public class Main {
	
	static int count1 = 1;
	static int count2 = 0;
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		int N = Integer.parseInt(br.readLine());
		int[] f = new int[N+1];
		
		fibo(N);
		
		f[1] = 1;
		f[2] = 1;
		
		for(int i = 3; i <= N; i++) {
			f[i] = f[i-1] + f[i-2];
			count2++;
		}
		
		bw.write(count1 + " " + count2);
		bw.close();
	}
	
	public static int fibo(int n) {
		if(n == 1 || n == 2) {
			return 1;
		}
		
		count1 ++;
		return fibo(n-1) + fibo(n-2);
	}
}
