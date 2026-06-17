import java.util.HashMap;
import java.util.Map;

public class ComputeCompute {
	public static String addInitial(String key, String value) {
		return key.charAt(0) + value;
	}
	
	public static String createValue(String key) {
		return key;
	}
	
	public static void main(String[] args) {
		var map1 = new HashMap<String, String>(
				Map.of("orange", "みかん"));
		
		map1.compute("orange", ComputeCompute::addInitial);
		map1.compute("melon", ComputeCompute::addInitial);
		System.out.println("compute          : " + map1);
		
		var map2 = new HashMap<String, String>(
				Map.of("orange", "みかん"));
	
		map2.computeIfPresent("orange", ComputeCompute::addInitial);
		map2.computeIfPresent("melon", ComputeCompute::addInitial);
		System.out.println("computeIfPresent : " + map2);
		
		var map3 = new HashMap<String, String>(
				Map.of("orange", "みかん"));
		
		map3.computeIfAbsent("orange", ComputeCompute::createValue);
		map3.computeIfAbsent("melon", ComputeCompute::createValue);
		System.out.println("computeIfAbsent  : " + map3);
	}
}
