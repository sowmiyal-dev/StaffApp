package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Staffmodel;
import service.StaffService;

@WebServlet("/StaffRegister")  
public class StaffRegisterController extends HttpServlet {

    StaffService staffservice = new StaffService();

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String role = request.getParameter("role");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        Staffmodel staff = new Staffmodel(id, name, role, password, email);

        String result = staffservice.staffregisterlogic(staff);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h1 style='color:green'>" + result + "</h1>");
        out.println("<a href='Stafflogin.jsp'>Go to Login</a>");
    }
}