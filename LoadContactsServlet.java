import java.io.*;
import java.sql.*;
// import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class LoadContactsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM contact")) {

            out.println("<html><head>");
            out.println("<style>");
            out.println("body{font-family:Arial;background:#f4f6f8;}");
            out.println("table{width:80%;margin:auto;border-collapse:collapse;background:white;}");
            out.println("th,td{padding:10px;border:1px solid #ddd;text-align:center;}");
            out.println("th{background:#2d6cdf;color:white;}");
            out.println(".topbar{position:absolute;right:20px;top:20px;}");
            out.println(".btn{padding:8px 12px;margin:5px;text-decoration:none;background:#2d6cdf;color:white;border-radius:5px;}");
            out.println("</style>");
            out.println("</head><body>");

            out.println("<div class='topbar'>");
            out.println("<a class='btn' href='add.html'>Create</a>");
            out.println("<a class='btn' href='update.html'>Update</a>");
            out.println("<a class='btn' href='delete.html'>Delete</a>");
            out.println("</div>");

            out.println("<h2 style='text-align:center'>Contacts List</h2>");

            out.println("<table>");
            out.println("<tr><th>ID</th><th>Name</th><th>Phone</th><th>Email</th><th>DOB</th></tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt(1) + "</td>");
                out.println("<td>" + rs.getString(2) + "</td>");
                out.println("<td>" + rs.getLong(3) + "</td>");
                out.println("<td>" + rs.getString(4) + "</td>");
                out.println("<td>" + rs.getDate(5) + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("</body></html>");

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}
