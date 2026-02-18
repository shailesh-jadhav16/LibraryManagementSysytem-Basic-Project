package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import Model.Book;
import util.DBConnection;
import util.FineUtil;

public class BookDAO {
	
	public void addBook(Book book)
	{
		try {
			Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement("insert into book values (?,?,?,?)");
			
			ps.setInt(1,book.getBookId());
			ps.setString(2, book.getBookName());
			ps.setString(3, book.getAuthor());
			ps.setBoolean(4,book.isAvailable());
			
			ps.executeUpdate();
			System.out.println("Update Successfully");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void viewBooks()
	{
		
		try
		{
			Connection con=DBConnection.getConnection();
			Statement st=con.createStatement();
			ResultSet rs=st.executeQuery("select * from book");
			
			while(rs.next())
			{
				System.out.println(
						rs.getInt("book_id")+ " | "+
						rs.getString("book_name")+" | "+
						rs.getString("author")+ " | Available: "+
						rs.getBoolean("Available")
						);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void issueBook(int bookId,int userId)
	{
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement ps1=con.prepareStatement(
					"insert into issued_books(book_id,user_id,issue_date) values(?,?,CURDATE())");
			
			ps1.setInt(1,bookId);
			ps1.setInt(2,userId);
			ps1.executeUpdate();
			
			PreparedStatement ps2=con.prepareStatement(
					"update book set available=false where book_id=?");
			ps2.setInt(1,bookId);
			ps2.executeUpdate();
			
			System.out.println("Updated succesfully");
			
					
					
				
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	 public void returnBook(int bookId) {
	        try {
	            Connection con = DBConnection.getConnection();

	            PreparedStatement ps =
	                con.prepareStatement(
	                    "SELECT issue_date FROM issued_books WHERE book_id=? AND return_date IS NULL");
	            ps.setInt(1, bookId);

	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                Date issueDate = rs.getDate(1);
	                Date returnDate = new Date(System.currentTimeMillis());
	                int fine = FineUtil.calculateFine(issueDate, returnDate);

	                PreparedStatement ps2 =
	                    con.prepareStatement(
	                        "UPDATE issued_books SET return_date=?, fine=? WHERE book_id=?");
	                ps2.setDate(1, returnDate);
	                ps2.setInt(2, fine);
	                ps2.setInt(3, bookId);
	                ps2.executeUpdate();

	                PreparedStatement ps3 =
	                    con.prepareStatement(
	                        "UPDATE book SET available = true WHERE book_id=?");
	                ps3.setInt(1, bookId);
	                ps3.executeUpdate();

	                System.out.println("Book Returned | Fine: ₹" + fine);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	       }
}

