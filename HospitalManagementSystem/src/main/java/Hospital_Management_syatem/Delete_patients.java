package Hospital_Management_syatem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Delete_patients {
	public static void main(String[] args) throws ClassNotFoundException,SQLException
	 {
		   //load and register the driver
		 Class.forName("com.mysql.cj.jdbc.Driver");
		 //establish connection
		 Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/Hospitals","root","root");

		 //create statement
		 Statement st=con.createStatement();
		 //execute the query
		 
		 int n=st.executeUpdate("delete from Patient where id=2");
		 if(n==0)
		 {
		 System.out.println("id not present");
		 }else
		 {
			 System.out.println(n+"patients removed");
		 }
		 con.close();
	 }
}
