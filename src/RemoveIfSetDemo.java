import java.util.HashSet;
import java.util.Set;

public class RemoveIfSetDemo {
	public static void main(String[] args) {
		Set<String> words = new HashSet<>(
				Set.of("Java", "Silver", "API", "Lambda", "Map"));
		
		words.removeIf(word -> word.length() <= 3);
		
		System.out.println(words);
	}
}
