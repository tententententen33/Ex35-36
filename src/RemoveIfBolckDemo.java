import java.util.ArrayList;
import java.util.List;

public class RemoveIfBolckDemo {
	public static void main(String[] args) {
		var list = new ArrayList<String>(
				List.of("Java", "Silver", "Lambda", "Bronze", "API"));
		
		list.removeIf(word -> {
			boolean shortWord = word.length() <= 3;
			boolean startsWithB = word.startsWith("B");
			return shortWord || startsWithB;
		});
		
		System.out.println(list);
	}
}
