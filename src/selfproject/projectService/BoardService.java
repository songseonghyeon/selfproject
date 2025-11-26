package selfproject.projectService;

import java.util.List;

import selfproject.projectDAO.BoardDAO;
import selfproject.projectDTO.BoardDTO;

public class BoardService {
	
	BoardDAO dao = new BoardDAO();
	
	public List<BoardDTO> selectAll(){
		return dao.selectAll();
	}

	public String insert(BoardDTO dto) {
		return dao.insert(dto);
	}
	
	public String complete(int board_key) {
		return dao.complete(board_key);
	}
	
	public String delete() {
		return dao.delete();
	}
	
	public List<String> select_myBoard(String employee_id) {
		return dao.select_myBoard(employee_id);
	}
	public List<String> select_myWriteBoard(String company_id) {
		return dao.select_myWriteBoard(company_id);
	}
	
}
