package selfproject.projectService;

import java.util.List;

import selfproject.projectDAO.ClientCompanyDAO;
import selfproject.projectDTO.ClientCompanyDTO;

public class ClientCompanyService {
	
	ClientCompanyDAO dao = new ClientCompanyDAO();
	public List<String> selectAll(){
		return dao.selectAll();
	}
	
	public String insert(ClientCompanyDTO dto) {
		return dao.insert(dto);
	}
	
	public String update_manager(ClientCompanyDTO dto) {
		return dao.update_manager(dto);
	}
	public String select_myInfo(String company_id) {
		return dao.select_myInfo(company_id);
	}
}
