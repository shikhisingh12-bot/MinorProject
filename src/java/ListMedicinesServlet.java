import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ListMedicinesServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        List<Object[]> list = new ArrayList<Object[]>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql:///mqm_db?useSSL=false", "root", "root");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM medicines");
            java.sql.Date today = new java.sql.Date(System.currentTimeMillis());
            while(rs.next()) {
                String status = "";
                java.sql.Date expiry = rs.getDate("expiry_date");
                if (expiry.before(today)) status = "Expired";
                else status = "Active";
                list.add(new Object[] {
                    rs.getInt("id"),
                    rs.getString("medicine_id"),
                    rs.getString("name"),
                    rs.getString("manufacturer"),
                    rs.getString("batch_no"),
                    expiry,
                    rs.getInt("created_by"),
                    status
                });
            }
            rs.close(); st.close(); con.close();

            request.setAttribute("medicineList", list);
            RequestDispatcher rd = request.getRequestDispatcher("admin_medicines.jsp");
            rd.forward(request, response);

        } catch(Exception e) {
            response.getWriter().println(e);
        }
    }
}
