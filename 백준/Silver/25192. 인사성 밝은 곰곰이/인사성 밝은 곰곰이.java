import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int N = Integer.parseInt(br.readLine());
		Set<String> set = new HashSet<>();
		int count = 0;
		
		for(int i = 0; i < N; i++) {
			String t = br.readLine();
			if(t.equals("ENTER")) {
				count += set.size();
				set = new HashSet<>();
				continue;
			}
			set.add(t);
		}
		
		count += set.size();

		bw.write(count+"");
		bw.close();
	}
}
