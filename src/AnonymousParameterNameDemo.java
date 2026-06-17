import java.util.function.IntConsumer;

public class AnonymousParameterNameDemo {
	public static void main(String[] args) {
		int radius = 10;
		
		IntConsumer c = new IntConsumer() {
			@Override
			public void accept(int radius) {
				System.out.println(Math.pow(radius, 2) * Math.PI);
			}
		};
		
		c.accept(5);
		System.out.println("外側のradius: " + radius);
	}
}
