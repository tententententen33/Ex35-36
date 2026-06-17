
public class ThisInLambdaAndAnonymous {
	private String name = "外側のクラス";

	public void test() {
		Runnable anonymous = new Runnable() {
			private String name = "匿名クラス";

			@Override
			public void run() {
				System.out.println("匿名クラスのthis.name: " + this.name);
			}
		};
		
		Runnable lambda = () -> {
			System.out.println("ラムダ式のthis.name: " + this.name);
		};

		anonymous.run();
		lambda.run();
	}

	public static void main(String[] args) {
		new ThisInLambdaAndAnonymous().test();
	}
}
