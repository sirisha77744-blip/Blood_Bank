package com.bloodbank.servlet;
import jakarta.servlet.annotation.*; import jakarta.servlet.http.*; import java.io.IOException;
@WebServlet("/logout") public class LogoutServlet extends HttpServlet { protected void doGet(HttpServletRequest q,HttpServletResponse r)throws IOException {q.getSession().invalidate();r.sendRedirect("login.jsp");} }
