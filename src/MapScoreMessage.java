import java.util.HashMap;
import java.util.Map;

public class MapScoreMessage {
	public static void main(String[] args) {
		Map<String, String> result = new HashMap<>(
				Map.of(
						"A001", "合格",
						"A002", "再試験",
						"A003", "合格"));
		
		result.replaceAll((id, status) -> id + ":" + status);
		
		System.out.println(result);
	}
}
