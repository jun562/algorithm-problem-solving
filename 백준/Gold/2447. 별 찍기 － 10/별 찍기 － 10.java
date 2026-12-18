import java.util.*;
import java.io.*;

public class Main {

	public static void main(String[] args) throws IOException {
		 BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		 BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		 
		 int N = Integer.parseInt(br.readLine());
		 char[][] star = new char[N][N];
		 
		 for(int i = 0; i < N; i++) {
			 for(int j = 0; j < N; j++) {
				 star[i][j] = '*';
			 }
		 }
		 
		 divide(0, 0, N, star);
		 
		 for(int i = 0; i < N; i++) {
			 for(int j = 0; j < N; j++) {
				 bw.write(star[i][j]+"");
			 }
			 bw.write("\n");
		 }
		 
		 bw.close();
		 
	}
	
	public static void divide(int r, int c, int size, char[][] star) {
		if(size == 1) {
			return;
		}
		
		int nextSize = size / 3;
		
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				int nr = r + i * nextSize;
				int nc = c + j * nextSize;
				
				if(i == 1 && j == 1) {
					for(int k = nr; k < nr + nextSize; k++) {
						for(int l = nc; l < nc + nextSize; l++) {
							star[k][l] = ' ';
						}
					}
					continue;
				}
				divide(nr, nc, nextSize, star);
			}
		}
		
	}

}
