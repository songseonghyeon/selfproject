package selfproject.projectService;

import java.util.List;

import selfproject.projectDAO.EmployeeDAO;
import selfproject.projectDTO.EmployeeDTO;

public class EmployeeService {
	EmployeeDAO dao = new EmployeeDAO();
	
	//전체 직원 조회
	public List<String> selectAll(){
		return dao.selectAll();
	}
	
	public String insert(EmployeeDTO dto) {
		return dao.insert(dto);
	}
	
	public String select_TodoCount(String employee_id) {
		return dao.select_TodoCount(employee_id);
	}
	
	public String select_myInfo(String employee_id) {
		return dao.select_myInfo(employee_id);
	}
	
	
	
}
