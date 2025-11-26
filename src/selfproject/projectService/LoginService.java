package selfproject.projectService;

import oracle.sql.LobPlsqlUtil;
import selfproject.projectDAO.LoginDAO;

public class LoginService {

	LoginDAO dao = new LoginDAO();
	public boolean login_emp(String id) {
		return dao.login_emp(id);
	}
	
	public boolean login_client(String id) {
		return dao.login_client(id);
	}
	
}
