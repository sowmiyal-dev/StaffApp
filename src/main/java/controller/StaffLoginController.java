package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Staffmodel;
import service.StaffService;

@WebServlet("/StaffLogin")
public class StaffLoginController extends HttpServlet {

    StaffService staffservice = new StaffService();

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String id = request.getParameter("id");
        String password = request.getParameter("password");

        Staffmodel staff = new Staffmodel();
        staff.setStaffid(id);
        staff.setStaffpassword(password);

        String result = staffservice.stafflogiclogin(staff);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h1>" + result + "</h1>");
        out.println("<a href='Stafflogin.jsp'>Back</a>");
    }
}