package helloworld;

public class Wrapper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int num =7;
//        Integer num1 = new Integer(num); // deprecated syntax
        // above concept is boxing
        
        Integer num1 = num; // autoboxing
//        int num2 = num1.intValue(); // unboxing
        int num2=num1; // auto-unboxing
        System.out.println(num2);
        
        String s= "12";
        int num3=Integer.parseInt(s);
        System.out.println(num3*2);
	}

}
