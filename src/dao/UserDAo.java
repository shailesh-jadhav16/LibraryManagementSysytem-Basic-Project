package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Model.User;
import util.DBConnection;

public class UserDAo {

	public User login(String username,String password)
	{
		try {
			Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from users where username=? and password=?");
			
			ps.setString(1, username);
			ps.setString(2, password);
			
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
				return new User(
						
						rs.getInt("user_id"),
						rs.getString("username"),
						rs.getString("password"),
						rs.getString("role")
						);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
