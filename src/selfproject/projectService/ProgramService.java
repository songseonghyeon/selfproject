package selfproject.projectService;

import java.util.List;

import selfproject.projectDAO.ProgramDAO;
import selfproject.projectDTO.ProgramDTO;

public class ProgramService {
	ProgramDAO dao = new ProgramDAO();
	
	//상품 모두 조회
	public List<String> selectAll(){
		return dao.selectAll();
	}
	public String insertAll(ProgramDTO dto){
		return dao.insertAll(dto);
	}
}
