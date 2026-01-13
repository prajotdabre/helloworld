package helloworld;

class Human{
	private int age;
	private String name;
	
	public Human(){ // Default Constructor
		age=18;
		name="John";
		// Every time an object is created, constructor is called
		// if constructor is not mentioned, Java creates constructor by default behind the scenes
		System.out.println(age);
	}
	
	public Human(int age, String name) { // Parametrized Constructor
		this.age=age;
		this.name=name;
	}
	
	public int getAge() {
		return age;
	}
//	public void setAge(int age,Human h1) {
//		age=age; same local and instance variable, maybe assigning value to itself, returns 0, here its a local variable
//	    Human obj1 = h1; // Old object reference passed here
//	    obj1.age=age;
//	} 
	
	public void setAge(int age) {
		this.age=age;
	}
	public String getName() {
		return name;
	}
	public void setName(String n) {
		name=n;
	}
	
	
}
public class Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Human h1 = new Human();
        Human h2 = new Human(22,"Kiki");
        System.out.println(h1.getName() + ":" + h1.getAge()); // this gives null:0, before assignment
//        h1.setAge(20,h1);
        h1.setAge(30);
        h1.setName("Prajot");
        
        System.out.println(h1.getName() + ":" + h1.getAge());
        System.out.println(h2.getName() + ":" + h2.getAge());
	}

}
