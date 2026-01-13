package helloworld;


class ABC{
	public ABC() {
		System.out.println("in constructor");
	}
	public void show() {
		System.out.println("show object");
	}
}
public class AnonymousObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       new ABC().show(); // AnonymousObject
       new ABC().show(); // will create another object if reused
	}

}
