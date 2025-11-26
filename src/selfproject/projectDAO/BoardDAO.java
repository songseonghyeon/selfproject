package selfproject.projectDAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import selfproject.projectDTO.BoardDTO;
import selfproject.projectDTO.EmployeeDTO;
import selfproject.util.DBUtil;

public class BoardDAO {
	
	//게시판 조회
	public List<BoardDTO> selectAll(){
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		String sql = "select * from board order by board_key";
		
		List<BoardDTO> dtoList = new ArrayList<BoardDTO>();
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.createStatement();
			rs = st.executeQuery(sql);
			
			while(rs.next()) {
				BoardDTO dto = new BoardDTO();
				dto.setBoard_key(rs.getInt("board_key"));
				dto.setClient_company_id(rs.getString("client_company_id"));
				dto.setTitle(rs.getString("title"));
				dto.setContent(rs.getString("content"));
				dto.setEmployee_id(rs.getString("employee_id"));
				dto.setWhen_date(rs.getDate("when_date"));
				dto.setComplete_flag(rs.getString("complete_flag"));
				dtoList.add(dto);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return dtoList;
	}

	//게시판 추가
	public String insert(BoardDTO dto) {
		Connection conn = null;
		PreparedStatement st = null;
		String message = null;
		String sql = "insert into board values (NULL,?,?,?,?,default,default)";
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			
			//st.setInt(1, dto.getBoard_key());
			st.setString(1, dto.getClient_company_id());
			st.setString(2, dto.getTitle());
			st.setString(3, dto.getContent());
			st.setString(4, dto.getEmployee_id());

			
			int result = st.executeUpdate();
			message = result + "건 추가";
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return message;
	}
	
	//게시판 완로
	public String complete(int board_key) {
		Connection conn = null;
		PreparedStatement st = null;
		String message = null;
		String sql = "update board set complete_flag = 'F' where board_key = ?";

		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setInt(1, board_key);
			
			int result = st.executeUpdate();
			message = result + "건 플래그 업데이트";
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return message;
	}
	
	//게시판 삭제
	public String delete() {
		Connection conn = null;
		Statement st = null;
		String sql = "delete from board where trunc(when_date-sysdate) < -10 "
				+ " and complete_flag = 'F'";
		String message = null;
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.createStatement();
			
			int result = st.executeUpdate(sql);
			message = result + "건 삭제 완료";
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return message;
	}
	
	public List<String> select_myBoard(String employee_id) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from board where employee_id = ? and complete_flag = 'T' order by board_key";
		List<String> str_arr = new ArrayList<String>();
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setString(1, employee_id);
			rs = st.executeQuery();
			while(rs.next()) {
				String message = null;
				int board_key = rs.getInt("board_key");
				String client_company_id = rs.getString("client_company_id");
				String title = rs.getString("title");
				String content = rs.getString("content");
				Date when_date = rs.getDate("when_date");
				
				message = board_key + "번"
						+ " 고객_id : " + client_company_id
						+ " 제목 : " + title
						+ " 내용 : " + content
						+ " 날짜 : " + when_date;
				str_arr.add(message);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return str_arr;
	}
	
	
	public List<String> select_myWriteBoard(String company_id) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from board where client_company_id = ? order by board_key";
		List<String> str_arr = new ArrayList<String>();
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setString(1, company_id);
			rs = st.executeQuery();
			while(rs.next()) {
				String message = null;
				int board_key = rs.getInt("board_key");
				String client_company_id = rs.getString("client_company_id");
				String title = rs.getString("title");
				String content = rs.getString("content");
				Date when_date = rs.getDate("when_date");
				String complete_flag = rs.getString("complete_flag");
				complete_flag = complete_flag.equals("T")? "미완료":"완료";
				
				message = board_key + "번"
						+ " 고객_id : " + client_company_id
						+ " 제목 : " + title
						+ " 날짜 : " + when_date
						+ " 내용 : " + content
						+ " 완료 : " + complete_flag;
				str_arr.add(message);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return str_arr;
	}
	
}
