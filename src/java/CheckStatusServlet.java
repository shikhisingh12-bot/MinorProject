import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CheckStatusServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        String medicineId = request.getParameter("medicineId");

        // Input validation
        if (medicineId == null || medicineId.trim().isEmpty()) {
            request.setAttribute("statusMsg", "Please enter a Medicine / QR ID.");
            RequestDispatcher rd = request.getRequestDispatcher("check_result.jsp");
            rd.forward(request, response);
            return;
        }

        String statusMsg = "Not found";

        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql:///mqm_db?useSSL=false", "root", "root");

            PreparedStatement ps1 = con.prepareStatement("SELECT expiry_date FROM medicines WHERE medicine_id=?");
            ps1.setString(1, medicineId);
            ResultSet rs1 = ps1.executeQuery();

            if(!rs1.next()) {
                statusMsg = "Medicine not registered";
            } else {
                Date expiry = rs1.getDate("expiry_date");
                Date today = new Date(System.currentTimeMillis());

                PreparedStatement ps2 = con.prepareStatement(
                  "SELECT result FROM tests WHERE medicine_id=? ORDER BY test_date DESC LIMIT 1");
                ps2.setString(1, medicineId);
                ResultSet rs2 = ps2.executeQuery();

                String testResult = null;
                if(rs2.next()) { testResult = rs2.getString("result"); }

                if(expiry.before(today)) {
                    statusMsg = "Expired – Do not use";
                } else if(testResult == null) {
                    statusMsg = "Not tested yet – use cautiously";
                } else if("FAIL".equalsIgnoreCase(testResult)
                          || "SUSPECT".equalsIgnoreCase(testResult)) {
                    statusMsg = "Counterfeit / Suspected – Do not use";
                } else {
                    statusMsg = "Authentic & safe";
                }
                rs2.close(); ps2.close();
            }
            rs1.close(); ps1.close(); con.close();
        } catch (Exception e) {
            statusMsg = "Error: " + e.getMessage();
        }

        request.setAttribute("statusMsg", statusMsg);
        RequestDispatcher rd = request.getRequestDispatcher("check_result.jsp");
        rd.forward(request, response);
    }
}
