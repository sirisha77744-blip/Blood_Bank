package com.bloodbank.servlet;
import jakarta.servlet.*; import jakarta.servlet.http.*; import jakarta.servlet.annotation.*; import java.io.IOException;
@WebServlet("/login") public class LoginServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException {
  String u=req.getParameter("username"), p=req.getParameter("password");
  if("admin".equals(u)&&"admin123".equals(p)){req.getSession().setAttribute("admin",true);res.sendRedirect("dashboard");}
  else {req.setAttribute("error","Invalid username or password");req.getRequestDispatcher("/login.jsp").forward(req,res);}
 }
}
