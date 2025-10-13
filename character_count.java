package serialisation;

public class character_count {
	public static void main(String[] args) {
		String s = "nisha";
		int count = 0;
		for (char c : s.toCharArray()) {
		if (c != ' ') {
		count++;
		}
		}
		System.out.println(count);
		}
		}


