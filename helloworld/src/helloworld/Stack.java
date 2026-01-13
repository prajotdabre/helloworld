package helloworld;

// Stack and Heap Memory

class Adder{
	int num = 5;
	public int add(int n1,int n2) {
		return n1+n2;
	}
}
public class Stack {
	public static void main(String[] args) {    	  
  	  Adder calc = new Adder();
  	  Adder calc1 = new Adder();
//  	  int r1=calc.add(3,4,5);
//  	  System.out.println(r1);
  	  calc.num=8;
  	  System.out.println(calc.num);
  	System.out.println(calc1.num);
    }
}
