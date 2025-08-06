package Com.google.berver;
import java.sql.*;
//import java.util.Scanner;
public class X {

	public static void main(String[] args) {
		Connection con = null ;
              try {
            	  
            	//  String sql = "create table Member (EID varchar(50), Ename varchar(100) ,salery varchar(100) ,city varchar(100))";
            	 
            	  //connection done 
            	  con= DriverManager.getConnection("jdbc:mysql://localhost:3306/youtube","root","@Utkarsh123");
            	  
            	  //take input 
//            	  Scanner sc = new Scanner(System.in) ;
//            	  String query = sc.nextLine();
//            	
            	  
            	 String query = "insert into member Values('100 ','utkarsh' ,' 10000' , 'sultanpur')";
            	  
            	  //write code 
            	  Statement stmnt  = con.createStatement();
            	  stmnt.executeUpdate(query);
            	  System.out.println("Created");
            	  
            	//  sc.close();
              }catch(Exception e) {
            	  e.printStackTrace();  
            	try {
            		con.close();
            		
            	}catch(Exception b) {
            		b.printStackTrace();
            	}
              }
	}
}