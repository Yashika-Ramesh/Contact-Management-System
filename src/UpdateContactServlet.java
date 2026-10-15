import java.io.*;
import java.sql.*;
// import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class UpdateContactServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "UPDATE contact SET phone_no=? WHERE c_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setLong(1, Long.parseLong(req.getParameter("phone")));
            ps.setInt(2, Integer.parseInt(req.getParameter("id")));

            ps.executeUpdate();

            res.sendRedirect("load");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
