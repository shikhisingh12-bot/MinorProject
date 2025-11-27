

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql:///mqm_db?useSSL=false", "root", "root");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                "select id,role from users where email='" + email +
                "' and password='" + password + "'");

            if (rs.next()) {
                int userId = rs.getInt("id");
                String role = rs.getString("role");

                HttpSession session = request.getSession();
                session.setAttribute("userId", userId);
                session.setAttribute("role", role);
                session.setAttribute("email", email);

                if ("ADMIN".equals(role))
                    response.sendRedirect("admin_dashboard.jsp");
                else if ("LAB".equals(role))
                    response.sendRedirect("lab_dashboard.jsp");
                else
                    response.sendRedirect("user_dashboard.jsp");

            } else {
                request.setAttribute("message", "Invalid email or password");
                RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
                rd.forward(request, response);
            }
            con.close();

        } catch(Exception e) {
            response.getWriter().println(e);
        }
    }
}
