import java.util.*;
import java.io.*;

public class Main {
	
	static int N;
	static int count = 0;
	static boolean[] iss1;
	static boolean[] iss2;
	static boolean[] iss3;
 	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		N = Integer.parseInt(br.readLine());
		iss1 = new boolean[N];
		iss2 = new boolean[2*N -1];
		iss3 = new boolean[2*N -1];
		
		backtrack(0);
		
		bw.write(count+"");
		bw.close();
	}
	
	public static void backtrack(int row) {
		if(row == N) {
			count ++;
			return;
		}
		
		for(int col = 0; col < N; col++) {
			if(iss1[col] || iss2[row+col] || iss3[row-col+N-1]) {
				continue;
			}
			
			iss1[col] = true;
			iss2[row + col] = true;
			iss3[row-col + N - 1] = true;
			
			backtrack(row+1);
			
			iss1[col] = false;
			iss2[row + col] = false;
			iss3[row-col + N - 1] = false;
		}
	}

}
