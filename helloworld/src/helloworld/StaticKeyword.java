package helloworld;


class Mobile{
	String brand;
	int price;
	static String name; // static helps to make variable common to (shared by) all objects
	
	static {
		name="Phone";
		System.out.println("in static block");
	}
	public Mobile() {
		brand="";
		price=200;
//		name="Phone";
		System.out.println("in constructor");
	}
	public void show() {
		System.out.println(brand + ":" + price + ":" + name);
	}
	
//	public static void show1(Mobile m) {
//		System.out.println("in static method");
//		System.out.println(brand + ":" + price + ":" + name);
		// cannot use non-static variable inside a static method
		// we cant know the object
		
//		System.out.println(m.brand + ":" + m.price + ":" + name);
//	}
}
public class StaticKeyword {

	public static void main(String[] args) throws ClassNotFoundException {
		// TODO Auto-generated method stub
		
		Class.forName("Mobile");
//        Mobile m1 = new Mobile();
//        m1.brand="Apple";
//        m1.price=200;
//        Mobile.name="SmartPhone"; // static variables must be called by their class names, not objects
        
//        Mobile m2 = new Mobile();
//        m2.brand="Samsung";
//        m2.price=300;
//        Mobile.name="SmartPhone";
//        
        Mobile.name="Phone";
        
//        m1.show();
//        m2.show();
        
//      Mobile.show(); will give error - Cannot make a static reference to the non-static method show() from the type Mobile
//        Mobile.show1();
//        Mobile.show1(m1);
	}

}
