package com.bloodbank.servlet;
import jakarta.servlet.*; import jakarta.servlet.http.*; import jakarta.servlet.annotation.*; import java.io.IOException; import com.bloodbank.store.Store; import com.bloodbank.model.BloodRequest;
@WebServlet("/requests") public class RequestServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse r)throws IOException,ServletException {if(q.getSession().getAttribute("admin")==null){r.sendRedirect("login.jsp");return;} q.setAttribute("requests",Store.requests);q.getRequestDispatcher("/requests.jsp").forward(q,r);}
 protected void doPost(HttpServletRequest q,HttpServletResponse r)throws IOException {if(q.getSession().getAttribute("admin")==null){r.sendRedirect("login.jsp");return;} Store.requests.add(new BloodRequest(Store.requestIds.getAndIncrement(),q.getParameter("patient"),q.getParameter("hospital"),q.getParameter("bloodGroup"),q.getParameter("units"),q.getParameter("phone")));r.sendRedirect("requests");}
}
