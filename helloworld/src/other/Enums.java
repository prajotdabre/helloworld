package other;


enum Status{
	Running,Failed,Pending,Success;
}
// cannot extend enum with another class
public class Enums {
    public static void main(String[] a) {
    	int i=5;
    	Status s = Status.Running;
//    	System.out.println(s.ordinal()); // numeric - 0,1,2,3
//    	
//    	Status[] ss = Status.values(); // all values
//    	for(Status x:ss) {
//    		System.out.print(x+" ");
    	
    	switch(s) {
    	case Running:
    		System.out.println("All good");
    		break;
    	case Failed:
    		System.out.println("Try again");
    		break;
    	case Pending:
    		System.out.println("Please wait");
    		break;
    	default:
    		System.out.println("Done");
    		break;
    	}
    	}
    }

