package helloworld;

// Method Overriding has same name and parameters
class X{
	public void show() {
		System.out.println("in X show");
	}
	public void config() {
		System.out.println("in X config");
	}
}

class Y extends X{
	public void show() {
		System.out.println("in Y show");
	}
}
public class Overriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Y obj = new Y();
        obj.show();
        obj.config();
	}

}
