package helloworld;

abstract class AAIC {
	public abstract void show();
	public abstract void config();
}
public class AbsAnoInnerClass {
     public static void main(String a[]) {
    	 AAIC obj = new AAIC() {
    		 public void show() {
    			 System.out.println("in show");
    		 }
    		 public void config() {
    			 System.out.println("in config");
    		 }
    	 }; // the object here is of anonymous inner class, not abstract class
    	 // can use multiple methods
    	 obj.show();
    	 obj.config();
    	 System.out.println(obj);
     }
}
