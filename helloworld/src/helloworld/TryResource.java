package helloworld;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TryResource {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
        int num = 0;
        // this enables auto closing of resource
        //BufferReader->Reader->Closeable->AutoCloseable
        try(BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));)
        {
        	System.out.println("enter number");
        	num = Integer.parseInt(bf.readLine());
        	System.out.println(num);
        }
        catch(Exception e)
        {
        	System.out.println("Something went wrong");
        }
        // finally executes irrespective of the exception, can be used without catch
        // used when we want to close the resource
//        finally
//        {
//        	System.out.println("Gracias");
//        	bf.close();
//        }
	}
	

}
