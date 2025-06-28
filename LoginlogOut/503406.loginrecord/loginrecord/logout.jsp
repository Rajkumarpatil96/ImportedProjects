<%@ page import="java.sql.*,java.util.*,java.text.*,java.text.SimpleDateFormat" %>
<%

int userid=Integer.parseInt(session.getAttribute("userid").toString());
String intime = session.getAttribute("intime").toString();
String url = "jdbc:mysql://localhost:3306/";
String dbName = "user_register";
String driver = "com.mysql.jdbc.Driver";
String username = "root"; 
String userPassword = "root";
Connection conn = null;

java.util.Date now = new java.util.Date();
String DATE_FORMAT = "yyyy-MM-dd hh:mm:ss";
SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT);
String strDateNew = sdf.format(now) ;
try
{
	Class.forName(driver).newInstance();
	conn = DriverManager.getConnection(url+dbName,username,userPassword);
	Statement st = conn.createStatement();
	String queryString = "update admin set outtime='"+strDateNew+"' where userid="+userid+" and intime='"+intime+"'";
	out.println(queryString);
	int i = st.executeUpdate(queryString);

	if(i>0)
	{
	session.invalidate();
	response.sendRedirect("home.jsp");
	}
	conn.close();
}
catch (Exception e)
{
	e.printStackTrace();
}
%> 

