package selfproject.projectDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import selfproject.projectDTO.ProgramDTO;
import selfproject.util.DBUtil;

public class ProgramDAO {
	
	public List<String> selectAll(){
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		String sql = "select * from program";
		
		List<String> dtoList = new ArrayList<String>();
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.createStatement();
			rs = st.executeQuery(sql);
			
			while(rs.next()) {
				String message = null;
				ProgramDTO dto = new ProgramDTO();
				dto.setProgram_id(rs.getString("program_id"));
				dto.setProgram_name(rs.getString("program_name"));
				dto.setPrice(rs.getInt("price"));
				dto.setVersion(rs.getString("version"));
				
				message = "상품이름 : " + dto.getProgram_name()
						+ " 가격 : " + dto.getPrice()
						+ " 버전 : " + dto.getVersion();
				
				dtoList.add(message);
			}
			
		} catch (SQLException e) {
			System.out.println("상품 데이터가 없습니다.");
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return dtoList;
	}
	
	public String insertAll(ProgramDTO dto){
		Connection conn = null;
		PreparedStatement st = null;
		//ResultSet rs = null;
		String sql = "insert into program values (?,?,?,?)";
		String message = null;
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			
			st.setString(1, dto.getProgram_id());
			st.setString(2, dto.getProgram_name());
			st.setInt(3, dto.getPrice());
			st.setString(4, dto.getVersion());
			
			int result = st.executeUpdate();
			
			message = result + "건 추가";
			
		} catch (SQLException e) {
			System.out.println("상품 데이터가 없습니다.");
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		return message;
	}
	
	
	
}
