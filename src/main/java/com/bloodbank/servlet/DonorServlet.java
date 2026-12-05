package com.bloodbank.servlet;
import jakarta.servlet.*; import jakarta.servlet.http.*; import jakarta.servlet.annotation.*; import java.io.IOException; import com.bloodbank.store.Store; import com.bloodbank.model.Donor;
@WebServlet("/donors") public class DonorServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse r)throws IOException,ServletException {if(q.getSession().getAttribute("admin")==null){r.sendRedirect("login.jsp");return;} q.setAttribute("donors",Store.donors);q.getRequestDispatcher("/donors.jsp").forward(q,r);}
 protected void doPost(HttpServletRequest q,HttpServletResponse r)throws IOException {if(q.getSession().getAttribute("admin")==null){r.sendRedirect("login.jsp");return;} String name=q.getParameter("name"),age=q.getParameter("age"),gender=q.getParameter("gender"),group=q.getParameter("bloodGroup"),phone=q.getParameter("phone"),city=q.getParameter("city"); if(name!=null&&!name.isBlank()&&phone!=null&&!phone.isBlank()) Store.donors.add(new Donor(Store.donorIds.getAndIncrement(),name,age,gender,group,phone,city)); r.sendRedirect("donors");}
}
