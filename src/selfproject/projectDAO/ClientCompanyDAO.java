package selfproject.projectDAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import selfproject.projectDTO.ClientCompanyDTO;
import selfproject.projectDTO.EmployeeDTO;
import selfproject.util.DBUtil;

public class ClientCompanyDAO {
	
	public List<String> selectAll(){
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		String sql = "select * from client_company";
		
		List<String> dtoList = new ArrayList<String>();
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.createStatement();
			rs = st.executeQuery(sql);
			
			while(rs.next()) {
				String message = null;
				ClientCompanyDTO dto = new ClientCompanyDTO();
				dto.setClient_company_id(rs.getString("client_company_id"));
				dto.setClient_company_name(rs.getString("client_company_name"));
				dto.setClient_manager(rs.getString("client_manager"));
				dto.setWork_count(rs.getInt("work_count"));
				
				message = "회사명 : " + dto.getClient_company_name()
						+ " 담당자 : " + dto.getClient_manager()
						+ " 요청 개수 : " + dto.getWork_count();
				
				dtoList.add(message);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return dtoList;
	}
	
	
	public String insert(ClientCompanyDTO dto) {
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "insert into client_company values (?,?,?,default)";
		String message = null;
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setString(1, dto.getClient_company_id());
			st.setString(2, dto.getClient_company_name());
			st.setString(3, dto.getClient_manager());
			
			int result = st.executeUpdate();
			message = result + "건 추가";
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return message;
	}
	
	public String update_manager(ClientCompanyDTO dto) {
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "update client_company set client_manager = ? where client_company_id = ?";
		String message = null;
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setString(1, dto.getClient_manager());
			st.setString(2, dto.getClient_company_id());
			
			int result = st.executeUpdate();
			
			message = result + "건 업데이트";
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return message;
	}
	
	public String select_myInfo(String company_id) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from client_company where client_company_id = ?";
		String message = null;
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setString(1, company_id);
			rs = st.executeQuery();
			
			EmployeeDTO dto = new EmployeeDTO();
			rs.next();
			String client_company_name = rs.getString("client_company_name");
			String client_manager = rs.getString("client_manager");
			int work_count = rs.getInt("work_count");
			
			message = "회사 이름 : " + client_company_name 
					+ "\n담당자 : " + client_manager
					+ "\n남은 작업 : " + work_count;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return message;
	}
	
	
}
