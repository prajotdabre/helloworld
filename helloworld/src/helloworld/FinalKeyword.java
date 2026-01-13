package helloworld;

// final class stops inheritance 
class Calci{
	public final void show() { // final method stops method overriding
		System.out.println("By Madrid");
	}
	public void add(int a, int b) {
		System.out.println(a+b);
	}
}

class AdvCalci{
	public void show() {
		System.out.println("By Barka");
	}
}
public class FinalKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       final int num = 5; // value cant be changed
       AdvCalci calci = new AdvCalci();
       calci.show();
//       calci.add(2,3);
	}

}
