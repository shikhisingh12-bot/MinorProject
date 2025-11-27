

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class RegisterServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql:///mqm_db?useSSL=false", "root", "root");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, ?)");
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, role);

            int rows = ps.executeUpdate();
            con.close();

            if(rows > 0)
                request.setAttribute("message", "Registration successful. You may now login.");
            else
                request.setAttribute("message", "Registration failed. Try another email.");

            RequestDispatcher rd = request.getRequestDispatcher("register.jsp");
            rd.forward(request, response);

        } catch(Exception e) {
            request.setAttribute("message", "Error: " + e.getMessage());
            RequestDispatcher rd = request.getRequestDispatcher("register.jsp");
            rd.forward(request, response);
        }
        response.sendRedirect("login.jsp");
    }
}
