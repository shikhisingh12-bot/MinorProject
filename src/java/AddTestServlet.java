import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AddTestServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("role") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Get form fields
        String medicineId = request.getParameter("medicineId");
        String testDate = request.getParameter("testDate");
        String testType = request.getParameter("testType");
        String result = request.getParameter("result");
        String score = request.getParameter("score");
        String remarks = request.getParameter("remarks");

        // Simple validation: required fields not empty
        if (medicineId == null || medicineId.trim().isEmpty() ||
            testDate == null || testDate.trim().isEmpty() ||
            testType == null || testType.trim().isEmpty() ||
            result == null || result.trim().isEmpty() ||
            score == null || score.trim().isEmpty()) {
            request.setAttribute("message", "All fields (except Remarks) are required. Please fill every field.");
            RequestDispatcher rd = request.getRequestDispatcher("add_test.jsp");
            rd.forward(request, response);
            return;
        }

        // Validate score is a number between 0 and 100
        int scoreInt = 0;
        try {
            scoreInt = Integer.parseInt(score);
            if (scoreInt < 0 || scoreInt > 100) {
                request.setAttribute("message", "Score must be between 0 and 100.");
                RequestDispatcher rd = request.getRequestDispatcher("add_test.jsp");
                rd.forward(request, response);
                return;
            }
        } catch (NumberFormatException e) {
            request.setAttribute("message", "Score must be a number.");
            RequestDispatcher rd = request.getRequestDispatcher("add_test.jsp");
            rd.forward(request, response);
            return;
        }

        // Accept only non-empty date, no strict regex check (type="date" input handles format in browser)
        // (If you want to convert DD-MM-YYYY to YYYY-MM-DD, add conversion logic here)

        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql:///mqm_db?useSSL=false", "root", "root");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO tests(medicine_id, test_date, test_type, result, score, remarks) VALUES (?, ?, ?, ?, ?, ?)");
            ps.setString(1, medicineId);
            ps.setString(2, testDate); // should always be YYYY-MM-DD from browser input
            ps.setString(3, testType);
            ps.setString(4, result);
            ps.setInt(5, scoreInt);
            ps.setString(6, remarks);

            ps.executeUpdate();
            con.close();

            request.setAttribute("message", "Test saved successfully");
            RequestDispatcher rd = request.getRequestDispatcher("add_test.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            request.setAttribute("message", "Error: " + e.getMessage());
            RequestDispatcher rd = request.getRequestDispatcher("add_test.jsp");
            rd.forward(request, response);
        }
    }
}
