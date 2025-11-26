package selfproject.projectController;

import java.util.Scanner;

import selfproject.common.ControllerInterface;
import selfproject.projectService.LoginService;

public class Login_client_Controller implements ControllerInterface{
	Scanner sc = new Scanner(System.in);
	LoginService loginService = new LoginService();
	static String loginUserId = null;
	
	@Override
	public void execute(Scanner sc) {
		this.sc = sc;
		
		System.out.println("===== 로그인 =====");
        System.out.print("ID 입력: ");
        String id = sc.next();

        boolean result = loginService.login_client(id);

        if(result) {
            System.out.println("로그인 성공!");
            loginUserId = id;
            // 로그인 성공 시 FrontController의 다음 메뉴로 이동
            new ClientController().execute(sc);
        } else {
            System.out.println("로그인 실패! 다시 시도하세요.");
        }
		
	}
	
}
