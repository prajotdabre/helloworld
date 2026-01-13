package helloworld;



class Obj{
	String model;
	int price;
	
	public String toString() {
		// overrides
		return model+" : "+price;
	}
	
	public boolean equals(Obj that) {
		return this.model.equals(that.model) && this.price==that.price ;
	
}
}
public class ObjectClass {
    
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Obj obj = new Obj();
        obj.model="Dell";
        obj.price=100;
        
        System.out.println(obj.toString());
        // by default, toString() method is called
        // calls class name, prints a hexa string - hashcode
        System.out.println(obj);
        
        Obj obj1 = new Obj();
        obj1.model="Dell2";
        obj1.price=100;
        
//        boolean res = obj==obj1; returns false
        boolean res = obj1.equals(obj); // calls equals from object class
        System.out.println(res);
        
	}

}

