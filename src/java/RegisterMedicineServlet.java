

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class RegisterMedicineServlet extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Integer userIdObj = session == null ? null : (Integer) session.getAttribute("userId");
        if (userIdObj == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        int userId = userIdObj.intValue();

        String medicineId = request.getParameter("medicineId");
        String name = request.getParameter("name");
        String manufacturer = request.getParameter("manufacturer");
        String batchNo = request.getParameter("batchNo");
        String expiryDate = request.getParameter("expiryDate");

        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql:///mqm_db?useSSL=false", "root", "root");

            Statement st = con.createStatement();
            st.executeUpdate(
                "insert into medicines(medicine_id,name,manufacturer,batch_no,expiry_date,created_by) " +
                "values('" + medicineId + "','" + name + "','" + manufacturer + "','" + batchNo + "','" + expiryDate + "',"+ userId +")"
            );

            con.close();
            request.setAttribute("message", "Medicine registered successfully");
            RequestDispatcher rd = request.getRequestDispatcher("register_medicine.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            response.getWriter().println(e);
        }
    }
}
