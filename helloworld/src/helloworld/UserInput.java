package helloworld;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

// System.out.println() belongs to PrintStreamClass
// out is static, println() is a method
public class UserInput {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
        System.out.println("Enter a number");
        // prints ASCII value. 0=48;a=97;A=65, reads only one character at a time
//        int num = System.in.read();
        // to get number , subtract by 48
//        System.out.println(num); 
//        InputStreamReader in = new InputStreamReader(System.in);
//        BufferedReader bf = new BufferedReader(in);
//        int num = Integer.parseInt(bf.readLine());
//        System.out.println(num); 
        
        // BufferedReader is a resource, can take i/p from anywhere
//        bf.close(); good practice, avoids resource leakage
        
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(num);
        
	}

}
