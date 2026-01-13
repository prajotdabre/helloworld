package other;

// class - class -> extends
// class - interface -> implements
// interface - interface -> extends
interface AB{ // by default every method is public abstract
//	int age;
//	String area; variables are final and static , they must be initialized
	// interfaces dont have their own memory in heap
	int age = 44;
	void show();
    void config();
}
interface X{
	void run();
}
interface Y extends X{
	
}
class B implements AB,Y{ // all methods must be defined here
	public void show() {
		System.out.println("in show");
	}
	public void config() {
		System.out.println("in config");
	}
	public void run() {
		System.out.println("in run");
	}
}
interface Computer{
	void code(); 
}
class Laptop implements Computer{
	public void code() {
		System.out.println("code,compile,run");
	}
}
class Desktop implements Computer{
	public void code() {
		System.out.println("code,compile,run,faster");
	}
}
class Developer{
	public void devApp(Computer lap) {
		lap.code();
	}
}

public class Interfaces {
    public static void main(String[] a) {
    	AB obj;
    	obj=new B(); // object of implements class
    	obj.show();
    	obj.config();
    	System.out.println(AB.age);
    	X obj1 = new B();
    	obj1.run();
    	Developer dev = new Developer();
    	Computer lap = new Laptop();
    	Computer desk = new Desktop();
    	dev.devApp(lap);
    	dev.devApp(desk);
    }
}

// Types of Interfaces - Normal, Functional Single Abstract Method, Marker(no methods) - for update compiler
// serialization - variables, save data in hard drive, destroy the object, saves memory