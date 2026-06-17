import java.util.HashMap;
import java.util.Map;

public class CollCompute {
	public static String trans(String key, String value) {
		return key.charAt(0) + value;
	}
	
	public static String trans (String key) {
		return key;
	}
	
	public static void main(String[] args) {
		var map = new HashMap<String, String>(
				Map.of("orange","みかん"));
		
		map.compute("orange", CollCompute::trans);
		map.compute("melon", CollCompute::trans);
		System.out.println(map);
	}
}
