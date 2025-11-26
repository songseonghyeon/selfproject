package selfproject.projectService;

import java.util.List;

import selfproject.projectDAO.SellProgramDAO;
import selfproject.projectDTO.ProgramDTO;
import selfproject.projectDTO.SellProgramDTO;

public class SellProgramService {

	SellProgramDAO dao = new SellProgramDAO();
	
	public List<String> selectAll(){
		return dao.selectAll();
	}
	
	public String insert(SellProgramDTO dto) {
		return dao.insert(dto);
	}
	
	public List<String> select_LeftDate(String client_company_id) {
		return dao.select_LeftDate(client_company_id);
	}
}
