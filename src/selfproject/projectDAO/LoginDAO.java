package selfproject.projectDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import selfproject.util.DBUtil;

public class LoginDAO {

    public boolean login_emp(String id) {
        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;
        boolean isOK = false;

        try {
            conn = DBUtil.dbConnect();
            String sql = "SELECT COUNT(*) FROM employee WHERE employee_id = ?";
            st = conn.prepareStatement(sql);
            st.setString(1, id);

            rs = st.executeQuery();
            if(rs.next()) {
                isOK = rs.getInt(1) == 1;
            }

        } catch(Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.dbDisconnect(conn, st, rs);
        }

        return isOK;
    }
    
    public boolean login_client(String id) {
        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;
        boolean isOK = false;

        try {
            conn = DBUtil.dbConnect();
            String sql = "SELECT COUNT(*) FROM client_company WHERE client_company_id = ?";
            st = conn.prepareStatement(sql);
            st.setString(1, id);

            rs = st.executeQuery();
            if(rs.next()) {
                isOK = rs.getInt(1) == 1;
            }

        } catch(Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.dbDisconnect(conn, st, rs);
        }

        return isOK;
    }
    
    
}
