package selfproject.projectDAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import selfproject.projectDTO.SellProgramDTO;
import selfproject.util.DBUtil;

public class SellProgramDAO {
	
	// 1. 계약 조회
	// 2. 계약 추가
	// 3. 계약 수정(update)
	
	public List<String> selectAll(){
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		String sql = "select * from sell_program order by sell_id";
		
		
		List<String> dtoList = new ArrayList<String>();
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.createStatement();
			rs = st.executeQuery(sql);
			
			while(rs.next()) {
				String message = null;
				SellProgramDTO dto = new SellProgramDTO();
				dto.setSell_id(rs.getInt("sell_id"));
				dto.setClient_company_id(rs.getString("client_company_id"));
				dto.setProgram_id(rs.getString("program_id"));
				dto.setEmployee_id(rs.getString("employee_id"));
				dto.setPrice_count(rs.getInt("price_count"));
				dto.setCurrent_flag(rs.getString("current_flag"));
				dto.setEos(rs.getDate("eos"));
				
				message = dto.getSell_id() + "번 "
						+ "회사id : " + dto.getClient_company_id()
						+ " 상품id : " + dto.getProgram_id()
						+ " 가격 : " + dto.getPrice_count()
						+ " eos : " + dto.getEos();
				
				dtoList.add(message);
			}
			if (dtoList.size() == 0) {
				System.out.println("계약 리스트가 없습니다.");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return dtoList;
	}
	
	public String insert(SellProgramDTO dto) {
		Connection conn = null;
		PreparedStatement st = null;
		PreparedStatement st2 = null;
		CallableStatement st3 = null;
		
		String sql = "insert into sell_program values (?,?,?,?,?,default,?)";
		String message = null;
		
		String sql2 = "update sell_program set current_flag = 'F' "
				+ " where client_company_id = ? and sell_id != ? and eos <= ?";
		
		//function 호출 계약 시 선택한 상품 금액 가져오기
		String sql3 = "{ ? = call find_price(?) }";
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st2 = conn.prepareStatement(sql2);
			st3 = conn.prepareCall(sql3);
			
			st.setInt(1, dto.getSell_id());
			st.setString(2, dto.getClient_company_id());
			st.setString(3, dto.getProgram_id());
			st.setString(4, dto.getEmployee_id());
			//총 삼품 수량 * 상품 가격 구현하기
			st.setInt(5, dto.getPrice_count());
			//st.setString(6, dto.getCurrent_flag());
			st.setDate(6, dto.getEos());
			
			st2.setString(1, dto.getClient_company_id());
			st2.setInt(2, dto.getSell_id());
			st2.setDate(3, dto.getEos());
			
			// ? 1번을 받아오는데 type은 integer로 받아오기
			st3.registerOutParameter(1, java.sql.Types.INTEGER);
			st3.setString(2, dto.getProgram_id());
			
			st3.execute();
			int outprice = st3.getInt(1);
			st.setInt(5, dto.getPrice_count()* outprice);
			int result = st.executeUpdate();
			int result2 = st2.executeUpdate();
			
			message = result + "건 추가, " + result2 + "건 수정";
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		return message;
	}
	
	//3. 고객의 상품 남은 기간 조회
	public List<String> select_LeftDate(String client_company_id) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select program_id, trunc(eos-sysdate) "
				+ " from sell_program where current_flag = 'T' "
				+ " and client_company_id = ?";
		
		
		List<String> result_list = new ArrayList<String>();
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setString(1, client_company_id);
			rs = st.executeQuery();
			
			while(rs.next()) {
				String message = null;
				if(rs.getInt(2) < 0) {
					message = "프로그램 id : " + rs.getString(1)+ " 남은 기간이 없습니다.";
				}else {
					message = "프로그램 id : " + rs.getString(1) + " 남은 기간 : " + rs.getInt(2) + "일";
				}
				result_list.add(message);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result_list;
	}
	
	
}
