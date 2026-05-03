import java.io.*;
import java.sql.*;
// import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class AddContactServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO contact VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(req.getParameter("id")));
            ps.setString(2, req.getParameter("name"));
            ps.setLong(3, Long.parseLong(req.getParameter("phone")));
            ps.setString(4, req.getParameter("email"));
            ps.setDate(5, Date.valueOf(req.getParameter("dob")));

            ps.executeUpdate();

            res.sendRedirect("load");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}