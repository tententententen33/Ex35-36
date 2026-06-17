import java.util.ArrayList;
import java.util.List;

public class NumberReplaceAll {
	public static void main(String[] args) {
		var scores = new ArrayList<Integer>(List.of(45, 68, 82, 100));
		
		scores.replaceAll(score -> Math.min(score + 10, 100));
		
		System.out.println(scores);
	}
}
