import java.util.ArrayList;
import java.util.List;

public class RemoveIfMethodReference {
	static boolean isShortWord(String word) {
		return word.length() <= 3;
	}
	
	public static void main(String[] args) {
		var list = new ArrayList<String>(
				List.of("Java", "Silver", "API", "Map"));
		
		list.removeIf(RemoveIfMethodReference::isShortWord);
		
		System.out.println(list);
	}
}
