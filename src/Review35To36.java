import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Review35To36 {
	public static void main(String[] args) {
		var words = new ArrayList<String>(
				List.of("Java", "Silver", "Lambda", "API"));
		
		words.replaceAll(word -> word.length() <= 4 ? word : word.substring(0,4));
		System.out.println("List.replaceAll: " + words);
		
		var scores = new HashMap<String, Integer>(
				Map.of("A001", 58, "A002", 74, "A003", 91));
		
		scores.replaceAll((id,score) -> Math.max(score, 60));
		System.out.println("Map.replaceAll: " + scores);
	}
}
