package com.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.Model.BookBean;

public class BookDAO {

	private static Connection con=null;
	private static ResultSet rs=null;
	private static PreparedStatement ps=null;



	private static Connection conn() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/sample","root","priyanka25");
			
		} catch (ClassNotFoundException |SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return con;
	}



//get all books
	public static List<BookBean> BookList() {
	    conn();

	    List<BookBean> list = new ArrayList<>();

	    try {
	        ps = con.prepareStatement("SELECT * FROM books");
	        rs = ps.executeQuery();

	        while (rs.next()) {
	            BookBean b = new BookBean();
	            b.setId(rs.getInt("id"));
	            b.setTitle(rs.getString("title"));
	            b.setAuthor(rs.getString("author"));
	            b.setPrice(rs.getDouble("price"));

	            list.add(b);
	        }

	   

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return list;

}



	public static void addBook(BookBean b) {
		// TODO Auto-generated method stub
		conn();
		try {
			ps=con.prepareStatement("insert into books(title,author,price)values(?,?,?)");
			ps.setString(1, b.getTitle());
			ps.setString(2, b.getAuthor());
			ps.setDouble(3, b.getPrice());
			ps.executeUpdate();
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}



	public static void DeleteBook(int id) {
		// TODO Auto-generated method stub
		conn();
		try {
			ps=con.prepareStatement("delete from books where id=?");
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}



	public static BookBean getBookById(int id) {
		// TODO Auto-generated method stub
		
		conn();
		BookBean b=null;
		try {
			ps=con.prepareStatement("select * from books where id=?");
			ps.setInt(1, id);
			rs=ps.executeQuery();
			
			if(rs.next()) {
				b=new BookBean();
				b.setId(rs.getInt("id"));
				b.setTitle(rs.getString("title"));
				b.setAuthor(rs.getString("author"));
				b.setPrice(rs.getDouble("price"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return b;
	}




	public static void updateBook(BookBean b) {
		// TODO Auto-generated method stub
		conn();
		try {
			ps=con.prepareStatement("update books set title=?, author=?,price=? where id=?");
			ps.setInt(4, b.getId());
			ps.setString(1, b.getTitle());
			ps.setString(2, b.getAuthor());
			ps.setDouble(3, b.getPrice());
			ps.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}