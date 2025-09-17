package Hospital_Management_syatem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class update_patients {
	public static void main(String[] args) throws ClassNotFoundException,SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Hospitals","root","root");
		Statement st=con.createStatement();
		st.executeUpdate("update Patient set diagnosis='Brain_Cancer' where id=1");
		System.out.println("row is updated");
		 ResultSet rs=st.executeQuery("select * from Patient where id=1 ");
		 while(rs.next())
		 {
			 System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3)+" "+rs.getString(4)+" "+rs.getString(5));
		 }
		con.close();
		
	}
}
