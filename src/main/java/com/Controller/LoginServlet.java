package com.Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.DAO.UserDAO;
import com.Model.UserBean;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");
		String password=request.getParameter("password");
		
		UserBean u=UserDAO.login(email,password);
		
		if (u != null) {
            // LOGIN SUCCESS
            HttpSession session = request.getSession();//create session
            session.setAttribute("user", u); // Store user info in session

            response.sendRedirect("ViewBookServlet");
        } else {
            // LOGIN FAIL
            response.sendRedirect("Login.jsp?msg=Invalid+Credentials");
        }
	}

}
