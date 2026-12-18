import java.util.*;
import java.io.*;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
	public static void main(String[] args) throws IOException {
		
		int N = Integer.parseInt(br.readLine());
		int count = (int) Math.pow(2, N) - 1;
		bw.write(count+"\n");
		hanoi(N, 1, 2, 3);		
		bw.close();

	}
	
	static void hanoi(int n, int from, int via, int to) throws IOException {
	    if (n == 1) {
	        bw.write(from + " " + to + "\n");
	        return;
	    }

	    hanoi(n - 1, from, to, via);
	    bw.write(from + " " + to + "\n");

	    hanoi(n - 1, via, from, to);
	}

}
