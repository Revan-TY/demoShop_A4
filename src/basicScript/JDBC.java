package basicScript;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JDBC {
 
	public static void main(String[] args) throws SQLException {
		
		String url="jdbc:mysql://localhost:3306/qspider";
		String usn="root";
		String psw="root";
		
		
		
		Connection connect = DriverManager.getConnection(url, usn,psw);//java with database
		Statement state = connect.createStatement();//open the data base interface
		state.execute("INSERT INTO students VALUES('AIDAN','123455');");
		System.out.println("Query executed.....");
//		ResultSet output = state.executeQuery("Select * from students;");
//		while (output.next()) {
//		String usn1 = output.getString("name");
//		String num1 = output.getString("number");
//        System.out.println(usn1 +" \t "+num1);
//		}
//        connect.close();

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	//	System.setProperty("webdriver.chrome.driver","./Softwares/);
	//	WebDriver  driver = new ChromeDriver();
//		
//		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sys","root","root" );
//		Statement state = con.createStatement();
//		 //String s ="INSERT INTO students VALUES('david',9089878)";
		//String s = "UPDATE students SET name='smith' where name='david' ";
//		ResultSet un = state.executeQuery("Select * from sys_config;");
//		un.next();
//		String data = un.getString("variable");
//     	String data1 = un.getString("value");
//		Date data2 = un.getDate("set_time");
//        System.out.println(data+" "+data1+" "+data2);
		//con.close();
//	      while(un.next())
//		{	
//		String data = un.getString("variable");
//		String data1 = un.getString("value");
	//	Date data2 = un.getDate("set_time");
//
//
//		System.out.print(data +" \t   "+data1+"  \t  "+data2 );
//		System.out.println(" ");
		//un.next();
		//}
//		System.out.println("executed....");

	}
	
	
	
}
