package com.bloodbank.servlet;
import jakarta.servlet.*; import jakarta.servlet.http.*; import jakarta.servlet.annotation.*; import java.io.IOException; import com.bloodbank.store.Store;
@WebServlet("/dashboard") public class DashboardServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse r)throws IOException,ServletException {if(q.getSession().getAttribute("admin")==null){r.sendRedirect("login.jsp");return;} q.setAttribute("donorCount",Store.donors.size());q.setAttribute("requestCount",Store.requests.size());q.getRequestDispatcher("/dashboard.jsp").forward(q,r);}
}
