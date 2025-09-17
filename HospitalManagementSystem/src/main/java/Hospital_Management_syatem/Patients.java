package Hospital_Management_syatem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Patients {
	public static void main(String[] args) throws ClassNotFoundException,SQLException
	 {
		   //load and register the driver
		 Class.forName("com.mysql.cj.jdbc.Driver");
		 //establish connection
		 Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/Hospitals","root","root");
		// System.out.println("connection successful....");
		 //create statement
		 Statement st=con.createStatement();
		 //execute the query
		 
		 st.execute("create table Patient(id integer, name varchar(25) , age integer,gender varchar(25),Diagnosis varchar(25))");
		 System.out.println("table created");
		 con.close();
	 }
}
