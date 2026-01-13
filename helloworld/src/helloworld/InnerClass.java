package helloworld;


class P{
	int age;
	public void show() {
		System.out.println("in show");
	}
	static class Q{ // but outer class wont be static here
		public void config() {
			System.out.println("in config");
		}
	}
}
public class InnerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		P obj = new P();
		obj.show();
		
//		P.Q obj1 = obj.new Q();
//		obj1.config();

		P.Q obj1 = new P.Q();
		obj1.config(); // will only work when inner class is static
	}

}
