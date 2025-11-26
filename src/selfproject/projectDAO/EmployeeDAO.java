package selfproject.projectDAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import selfproject.projectDTO.EmployeeDTO;
import selfproject.util.DBUtil;

public class EmployeeDAO {
	
	//1. 전체 직원 조회
	public List<String> selectAll(){
		
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		String sql = "select * from employee";
		
		List<String> dtoList = new ArrayList<String>();
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.createStatement();
			rs = st.executeQuery(sql);
			while(rs.next()) {
				String message = null;
				EmployeeDTO dto = new EmployeeDTO();
				dto.setEmployee_id(rs.getString("employee_id"));
				dto.setEmployee_name(rs.getString("employee_name"));
				dto.setWork_count(rs.getInt("work_count"));
				dto.setHire_date(rs.getDate("hire_date"));
				dto.setRetire(rs.getString("retire"));
				dto.setPosition(rs.getString("position"));
				dto.setAssigned_product_count(rs.getInt("assigned_product_count"));
				
				message = "직원 이름 : " + dto.getEmployee_name() 
						+ "\n직급 : " + dto.getPosition()
						+ "\n맡은 업무 : " + dto.getAssigned_product_count() + "개"
						+ "\n처리해야할 일 : " + dto.getWork_count()
						+ "\n입사일 : " + dto.getHire_date() + "\n";
				
				dtoList.add(message);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return dtoList;
	}
	
	//2.직원 추가
	public String insert(EmployeeDTO dto) {
		
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "insert into employee values (?,?,default,default,default,?,default)";
		String message = null;
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setString(1, dto.getEmployee_id());
			st.setString(2, dto.getEmployee_name());
			st.setString(3, dto.getPosition());
			
			int result = st.executeUpdate();
			message = result + "명 직원 추가";
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return message;
	}
	
	
	//3.처리해야할 일(직원)
	public String select_TodoCount(String employee_id) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select employee_name, work_count from employee where employee_id = ?";
		String message = null;
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setString(1, employee_id);
			rs = st.executeQuery();
			
			EmployeeDTO dto = new EmployeeDTO();
			rs.next();
			String emp_name = rs.getString("employee_name");
			int work_count = rs.getInt("work_count");
			
			message = "직원 이름 : " + emp_name + " 처리해야할 일 : " + work_count + "건";
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return message;
	}
	
	//나의 정보 조회
	public String select_myInfo(String employee_id) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from employee where employee_id = ?";
		String message = null;
		
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setString(1, employee_id);
			rs = st.executeQuery();
			
			EmployeeDTO dto = new EmployeeDTO();
			rs.next();
			String emp_name = rs.getString("employee_name");
			String position = rs.getString("position");
			int work_count = rs.getInt("work_count");
			int assigned_product_count = rs.getInt("assigned_product_count");
			Date hire_date = rs.getDate("hire_date");
			
			message = "직원 이름 : " + emp_name 
					+ "\n직급 : " + position
					+ "\n맡은 업무 : " + assigned_product_count + "개"
					+ "\n처리해야할 일 : " + work_count
					+ "\n입사일 : " + hire_date;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return message;
	}
	
	
	
}
