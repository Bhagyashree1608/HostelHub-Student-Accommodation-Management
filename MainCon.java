package com.InfoPlanet;

import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;

public class MainCon {
	Connection c;
	Statement s;
	MainCon(){
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		c=DriverManager.getConnection("jdbc:mysql://localhost:3306/hostel","root","root");
		s=c.createStatement();
	    }
		catch(Exception e)
		{
			e.printStackTrace();
		}

}
}
