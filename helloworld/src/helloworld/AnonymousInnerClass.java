package helloworld;


class AIC{
	public void show() {
		System.out.println("in A show");
	}
}
public class AnonymousInnerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AIC aic = new AIC() {
			public void show() {
				System.out.println("in new show");
			}
		};
        aic.show();
        // provides new implementation without the need of inheritance
        // actually a inner class
	}

}
