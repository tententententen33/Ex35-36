import java.util.HashMap;
import java.util.Map;

public class MapScoreReplace {
	public static void main(String[] args) {
		var scores = new HashMap<String, Integer>(
				Map.of("A001", 58, "A002", 74, "A003", 91));
		
		scores.replaceAll((id, score) -> {
			if (score < 60) {
				return 60;
			}
			return score;
		});
		
		System.out.println(scores);
	}
}
