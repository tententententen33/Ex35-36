
public class MethodLambdaScope {
	public static void main(String[] args) {
		int radius = 10;
		
		Runnable circle = () -> {
			double area = Math.pow(radius, 2) * Math.PI;
			System.out.println("円の面積: " + area);
		};
		
		circle.run();
	}
}
