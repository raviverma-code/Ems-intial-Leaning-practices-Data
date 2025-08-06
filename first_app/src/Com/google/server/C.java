package Com.google.server;
import java.io.*;
public class C {
	public static void main(String[] args) {
		
	try {
    File f1 = new File("C:\\file\\t1.txt");
    int length = (int)f1.length();
    
    FileReader fr = new FileReader("C:\\file\\t1.txt");
    
    char array[] = new char[length];
    		fr.read(array);
	fr.close();
	for(char x :array) {
		System.out.print(x);
	}
	System.out.println("done");
	}catch(Exception e ) {
	e.printStackTrace();	
	}
}}
