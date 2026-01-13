package helloworld;
import other.A;

class C extends A{
	public void abc() {
		System.out.println(marks);
	}
}

public class AccessModifiers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C obj = new C();
//		System.out.println(obj.marks); 
		obj.abc();
		B obj1 = new B();
		System.out.println(obj1.marks);
		obj.show();

	}

}
