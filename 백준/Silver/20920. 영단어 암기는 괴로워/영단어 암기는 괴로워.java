import java.util.*;
import java.io.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		Map<String, Integer> map = new HashMap<>();
		List<String> list = new ArrayList<>();
		
		for(int i = 0 ; i < N; i++) {
			String word = br.readLine();
			if(word.length() < M) {
				continue;
			}
			
			if(map.containsKey(word)) {
				map.put(word,map.get(word) + 1);
			} else {
				list.add(word);
				map.put(word,1);
			}
		}
		
		Collections.sort(list, (a,b) -> {
			if (map.get(a) != map.get(b)) {
				return map.get(b) - map.get(a);
			}
			
			if (a.length() != b.length()) {
				return b.length() - a.length();
			}
			
			return a.compareTo(b);
		});
		
		for(int i = 0; i < list.size(); i++) {
			bw.write(list.get(i) + "\n");
		}
		
		bw.close();
		
	}

}
