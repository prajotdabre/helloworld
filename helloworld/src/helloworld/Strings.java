package helloworld;

public class Strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String name = "abc";
        name+="def"; // New object is created at a different address
        System.out.println("hello " + name);
        System.out.println(name.charAt(0));
//        System.out.println(name.concat("def")); Concatenation
        
        // String Constant Pool, s1 s2 same address but different references
        String s1 = "Prajot";
        String s2 = "Prajot";
        System.out.println(s1==s2);
        
        // Mutable strings - change
        // Immutable strings - no change
        // By default, strings are immutable, use StringBuilder and StringBuffer instead
        
        StringBuffer sb = new StringBuffer("paju");
        System.out.println(sb.capacity()); // name length + 16 extra to reduce relocation in heap memoryi.e 4+16=20
	    System.out.println(sb);
	    sb.deleteCharAt(2);
	    sb.insert(2,"dabre");
	    sb.setLength(30);
	    sb.ensureCapacity(100);
	    System.out.println(sb);
	    String str = sb.toString();
	    
	    // String Buffer - thread safe
	    // String Builder - not thread safe
	}

}
