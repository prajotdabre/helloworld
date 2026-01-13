package helloworld;


class DE{
	public void show() throws ClassNotFoundException
	{
		Class.forName("PJ");
	}
}
public class DuckingExceptions {
     static
     {
    	 System.out.println("Class loaded");
     }
	public static void main(String[] args)  {
		// TODO Auto-generated method stub
        DE de = new DE();
        try
        {
          de.show();
        }
        catch(ClassNotFoundException e)
        {
//        	e.printStackTrace();
        	// prints the entire stack of methods
        	System.out.println("no class found");
        }
	}

}
