package com.Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.DAO.BookDAO;
import com.Model.BookBean;

@WebServlet("/AddBookServlet")
public class AddBookServlet extends HttpServlet {
	 private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String title=request.getParameter("title");
		String author=request.getParameter("author");
		double price=Double.parseDouble(request.getParameter("price"));
		
		BookBean b=new BookBean();
		b.setTitle(title);
		b.setAuthor(author);
		b.setPrice(price);
		
		BookDAO.addBook(b);
		
		
		response.sendRedirect("ViewBookServlet?msg=Book+added+successfully");
		
		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("user") == null) {
		    response.sendRedirect("Login.jsp");
		    return;
		}
	}

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		request.getRequestDispatcher("AddBook.jsp").forward(request, response);
	}

}
