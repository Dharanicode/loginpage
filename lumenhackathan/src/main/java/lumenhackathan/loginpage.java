package lumenhackathan;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class loginpage  extends HttpServlet{
	
	  protected static  String url="jdbc:mysql://localhost/db_name";
	  protected static  String username1="";
	  protected static  String password="";
	   public void doGet(HttpServletRequest req,HttpServletResponse res) {
		 
		    //login page-subscribtion management
		 
		  try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    
		  res.setContentType("text/html");
		  
		
		  String username=req.getParameter("username");
		  String password=req.getParameter("password");
		  String role=req.getParameter("user");
		  
		  
		  Connection con = DriverManager.getConnection(url, username, password);
		  String query="select*from table_name(username,password)  where username=?  and password=?)";
		  PreparedStatement pst=con.prepareStatement(query);
		  
		  pst.setString(1,username);
		  pst.setString(2,password);
		  ResultSet rs=pst.executeQuery();
		  if(rs.next() && "user".equalsIgnoreCase(role))
          { 
       	   res.sendRedirect("");
          }
		  if(rs.next() && "admin".equalsIgnoreCase(role))
          { 
       	   res.sendRedirect("");
          }
		 
		  
	   }catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			  } catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 	  
				  
		  
		  
		 
		  
		 
	 }

} 
