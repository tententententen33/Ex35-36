import java.util.HashMap;
import java.util.Map;

public class MergeNamesByClass {
	public static void main(String[] args) {
		String[][] data = {
				{ "A", "佐藤" },
				{ "B", "鈴木" },
				{ "A", "田中" },
				{ "A", "高橋" },
				{ "B", "伊藤" }
		};

		Map<String, String> namesByClass = new HashMap<>();

		for (String[] row : data) {
			String className = row[0];
			String name = row[1];
			namesByClass.merge(className, name, (oldNames, newName) -> oldNames +
					"、" + newName);
		}

		System.out.println(namesByClass);
	}
}