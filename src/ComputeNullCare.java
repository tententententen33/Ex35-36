import java.util.HashMap;
import java.util.Map;

public class ComputeNullCare {
	public static void main(String[] args) {
		var map = new HashMap<String, Integer>(
				Map.of("Java", 1));
		
		map.compute("Java", (key, value) -> value + 1);
		map.compute("Lambda", (key, value) -> {
			if (value == null) {
				return 1;
			}
			return value + 1;
		});
		
		System.out.println(map);
	}
}
