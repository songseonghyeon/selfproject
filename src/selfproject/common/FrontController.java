package selfproject.common;

import java.util.Scanner;

import selfproject.projectController.AdminController;
import selfproject.projectController.Login_client_Controller;
import selfproject.projectController.Login_emp_Controller;

public class FrontController {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean isStop = false;
		ControllerInterface controller = null;
		
		while(!isStop) {
			System.out.println("1.관리자 2.사용자 3.직원 99.종료");
			System.out.print("작업선택>>");
			int job = sc.nextInt();
			switch(job) {
				case 1->{ controller = new AdminController();}
				case 2->{ controller = new Login_client_Controller();}
				case 3->{ controller = new Login_emp_Controller();}
				case 99->{isStop = true; controller=null;}
				default->{
					System.out.println("다시 작업선택");
					controller=null;
				}
			}
			if(controller!=null) {
				controller.execute(sc);
			}
		}
		sc.close();
		System.out.println("============프로그램 종료===========");
	}
}
