import java.util.*;
import java.io.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st;
		
		Set<String> s = new HashSet<>();
		s.add("ChongChong");
		
		int N = Integer.parseInt(br.readLine());
		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			String t1 = st.nextToken();
			String t2 = st.nextToken();
			if(s.contains(t1) || s.contains(t2)) {
				s.add(t1);
				s.add(t2);
			}	
		}
		
		if(s.size() == 1) {
			bw.write("0");
		} else {
			bw.write(s.size()+"");
		}
		
		bw.close();
	}

}
