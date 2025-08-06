package Com.google.server;

import java.util.*;
import java.io.*;
//import java.io.File;
//import java.io.FileReader;
//import java.io.FileWriter;

public class A {
	String input;

	public static void main(String arg[]) {
		try {
			A a1 = new A();
			System.out.println("Enter your Sentances: ");
			Scanner sc = new Scanner(System.in);
			a1.input = sc.nextLine();
			
			FileWriter fw = new FileWriter("c:\\file\\f12.txt" ,true);
			fw.write(a1.input);
			fw.close();
			
			File f = new File("c:\\file\\f12.txt");
			int x = (int) f.length();
            System.out.println(x);
			

			FileReader fr = new FileReader("c:\\file\\f12.txt");
			char array[] = new char[x];
			fr.read(array);
			
			for (char ch : array) {
				System.out.print(ch);

			}
			fr.close();
			sc.close();
			System.out.println();
			System.out.println("end");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}