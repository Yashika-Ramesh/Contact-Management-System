import java.io.*;
import java.sql.*;
// import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class DeleteContactServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "DELETE FROM contact WHERE c_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(req.getParameter("id")));

            ps.executeUpdate();

            res.sendRedirect("load");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}