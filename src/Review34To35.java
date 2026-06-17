import java.util.function.Consumer;

public class Review34To35 {
	public static void walkArray(String[] data, Consumer<String> action) {
		for (String value : data) {
			action.accept(value);
		}
	}
	
	public static void main(String[] args) {
		String[] data = {"Java", "Silver", "Lambda"};
		
		walkArray(data, value -> System.out.println("[" + value + "]"));
		walkArray(data, value -> System.out.println(value.length()));
		walkArray(data, value -> System.out.println(value.toUpperCase()));
	}
}
