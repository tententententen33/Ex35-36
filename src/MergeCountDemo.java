import java.util.HashMap;
import java.util.Map;

public class MergeCountDemo {
	public static void main(String[] args) {
		String[] words = {
				"Java", "API", "Java", "Lambda", "API", "Java"};
		Map<String, Integer> countMap = new HashMap<>();
		
		for (String word : words) {
			countMap.merge(word, 1, (oldValue, newValue) -> 
										oldValue + newValue);
		}
		
		System.out.println(countMap);
	}
}
