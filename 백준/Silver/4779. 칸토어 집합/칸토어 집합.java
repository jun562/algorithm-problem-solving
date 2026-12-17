import java.util.*;
import java.io.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		String line;
		while((line = br.readLine())!=null) {
			int num = Integer.parseInt(line);
			int count = 1;
			for(int i = 0; i < num; i++) {
				count *= 3;
			}
			char[] set = new char[count];
			for(int i = 0; i < count; i ++) {
				set[i] = '-';
			}
			
			divide(0, count-1, set);
			
			for(int i =0; i < count; i++) {
				bw.write(set[i]+"");
			}
			
			bw.write("\n");
			
		}
		bw.close();
	}
	
	public static void divide(int start, int end, char[] set) {
		if(start == end) {
			return;
		}
		
		int r = start + (end - start + 1) / 3;
		int l = start + (end - start + 1) / 3 * 2;
		for(int i = r; i < l; i++) {
			set[i] = ' ';
		}
		divide(start, r - 1, set);
		divide(l, end,set);
	}

}
