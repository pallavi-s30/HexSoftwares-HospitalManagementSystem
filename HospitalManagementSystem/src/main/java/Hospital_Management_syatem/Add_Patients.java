package Hospital_Management_syatem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Add_Patients {
public static void main(String[] args) throws ClassNotFoundException,SQLException
	
	{
	  Class.forName("com.mysql.cj.jdbc.Driver");
	  
	  Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Hospitals","root","root");
	  Statement st=con.createStatement();
	  st.executeUpdate("insert into Patient values(1,'john',25,'Male','typhoid')");
	  st.executeUpdate("insert into Patient values(2,'rashi',30,'Female','fever')");
	  st.executeUpdate("insert into Patient values(3,'johnny',20,'Male','cold')");
	  
	  System.out.println("rows inserted");
	  con.close();
	  
	}
}
