package other;

// Functional Interface - SAM(single abstract method)
// Java 8 feature
@FunctionalInterface
interface Fun{
	void show(int i);
//	void run(); only one method
}

//class Gun implements Fun{
//	public void show()
//	{
//		System.out.println("in show");
//	}
//}
public class FunInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//        Fun fun = new Fun()
//        		{
//        	public void show()
//        	{
//        		System.out.println("in show");
//        	}
//        		};
		// Lambda Expressions - only work with Functional Interface
		// if multiple lines, use curly braces{}
//		Fun fun = ()-> System.out.println("in show");
		// For parameters
		// No need to mention variable type
		// saves amount of files, no new file created
		Fun fun = i->System.out.println("in show "+i);
        
        fun.show(5);
	}

}
