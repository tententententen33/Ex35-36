import java.util.HashMap;
import java.util.Map;

public class ComputeScoreDemo {
	public static void main(String[] args) {
		var scores = new HashMap<String, Integer>(
				Map.of("A001", 70, "A002", 55));
		
		scores.computeIfPresent("A002", (id, score) -> Math.max(score, 60));
		scores.computeIfAbsent("A003", id -> 0);
		scores.compute("A001", (id, score) -> score + 5);
		System.out.println(scores);
	}
}
