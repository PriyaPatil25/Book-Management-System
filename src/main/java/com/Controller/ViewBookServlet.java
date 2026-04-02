package com.Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.DAO.BookDAO;
import com.Model.BookBean;


@WebServlet("/ViewBookServlet")
public class ViewBookServlet extends HttpServlet {
	 private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//call dao
		List<BookBean>list=BookDAO.BookList();

		//send data to jsp
		request.setAttribute("booklist", list);

		//forward data to jsp
		RequestDispatcher rd=request.getRequestDispatcher("ViewBooks.jsp");
		rd.forward(request, response);
		
		HttpSession session = request.getSession(false); // Get existing session, don't create a new one
		if (session == null || session.getAttribute("user") == null) {
			response.sendRedirect("Login.jsp?msg=Please+login+first");
			return;
		}
	}


	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
