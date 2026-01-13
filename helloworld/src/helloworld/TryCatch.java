package helloworld;


// Custom Exception
class MyException extends Exception
{
	public MyException(String s)
	{
		super(s);
	}
}
public class TryCatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int i = 20;
        int j = 0;
        int nums[] = new int[5];
        String str = null;
        
        try
        {
        	j=18/i;
//        	if(j==0)
//        		throw new ArithmeticException("Dont print 0"); // when we want to call exception
        	if(j==0)
        		throw new MyException("Dont print 0");
        	System.out.println(str.length());
        	System.out.println(nums[1]);
        	System.out.println(nums[5]);
        }
        // Arithmetic exception extends Runtime exception	
        catch(MyException e) // throws an object from Exception class
        {
//        	printing the exception
        	j=18/1;
        	System.out.println("cannot divide by zero "+e);
        }
        catch(ArrayIndexOutOfBoundsException e) {
        	System.out.println("Limit over "+e);
        }
        // Exception is a parent class, handles all exceptions
        // when child and parent, put parent at bottom
        // Exception extends Throwable
        catch(Exception e)
        {
           	System.out.println("Something went wrong");
        }
        
        System.out.println(j);
	}

}

// Exception Hierarchy
// Object -> Throwable(class) -> Error(cannot be handled) -> Thread Death / VM Error / OutOfMemory Error / IO Error
// Throwable -> Exception -> unchecked(Runtime)/checked(SQL/IO)
// compulsourily handle checked exceptions
// Runtime(unchecked) -> Arithmetic/ArrayIndex/NullPointer
// able ending in Java are interfaces (Runnable)
