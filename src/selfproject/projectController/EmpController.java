package selfproject.projectController;

import java.util.Scanner;

import selfproject.common.ControllerInterface;
import selfproject.projectService.BoardService;
import selfproject.projectService.EmployeeService;
import selfproject.projectView.BoardView;
import selfproject.projectView.EmployeeView;

public class EmpController implements ControllerInterface{
	
	Scanner sc = new Scanner(System.in);
	EmployeeService empService = new EmployeeService();
	BoardService boardService = new BoardService();
	String login_id = Login_emp_Controller.loginUserId;
	
	
	
	@Override
	public void execute(Scanner sc) {
		this.sc = sc;
		boolean isStop = false;
		while (!isStop) {
			EmployeeView.menu2();
			int job = sc.nextInt();
			System.out.println();
			switch (job) {
			case 1->{f_select_myInfo();}//1.나의 정보
			case 2->{f_select_TodoCount();}//2.남은 할일 개수
			case 3->{f_select_myBoard();}//3.업무요청 확인
			case 4->{f_complete_board();}//4. 업무요청 플래그 완료
			case 99 -> {
				isStop = true;
			}
			default -> {
				System.out.println("작업없음!");
			}
			}
		}
		
	}
	
	private void f_select_myBoard() {
		// TODO Auto-generated method stub
		EmployeeView.select_myBoard(boardService.select_myBoard(login_id));
		
	}

	private void f_select_myInfo() {
		// TODO Auto-generated method stub
		EmployeeView.print_employee(empService.select_myInfo(login_id));
	}

	private void f_select_TodoCount() {
		//2.처리해야할 일(직원)
		EmployeeView.print_employee(empService.select_TodoCount(login_id));
	}
	
	private void f_complete_board() {
		// 4. 플래그 업데이트
		System.out.println("완료할 게시판 번호를 작성해주세요.");
		int num = sc.nextInt();
		
		BoardView.print_board(boardService.complete(num));
	}
}
