package selfproject.projectController;

import java.util.Scanner;

import selfproject.common.ControllerInterface;
import selfproject.projectDTO.BoardDTO;
import selfproject.projectDTO.ClientCompanyDTO;
import selfproject.projectService.BoardService;
import selfproject.projectService.ClientCompanyService;
import selfproject.projectService.SellProgramService;
import selfproject.projectView.BoardView;
import selfproject.projectView.ClientCompanyView;
import selfproject.projectView.ClientView;
import selfproject.projectView.SellProgramView;

public class ClientController implements ControllerInterface{

	Scanner sc = new Scanner(System.in);
	ClientCompanyService clientService = new ClientCompanyService();
	BoardService boardService = new BoardService();
	SellProgramService sellProgramService = new SellProgramService();
	String login_id = Login_client_Controller.loginUserId;
	
	@Override
	public void execute(Scanner sc) {
		this.sc = sc;
		boolean isStop = false;
		while (!isStop) {
			ClientView.menu2();
			int job = sc.nextInt();
			System.out.println();
			switch (job) {
			case 1->{f_select_myInfo();}//1.나의 정보
			case 2->{f_update_manager();}//2.담당자 변경
			case 3->{f_insert_board();}//3.게시판 추가
			case 4->{f_select_myWriteBoard();}//4.내가 쓴 게시판 보기
			case 5->{f_select_LeftDate();}//5.상품별 남은 기간
			case 99 -> {
				isStop = true;
				System.out.println("로그아웃\n");
			}
			default -> {
				System.out.println("작업없음!");
			}
			}
		}
	}
	//1.회원가입

	
	private void f_select_myWriteBoard() {
		BoardView.print_board(boardService.select_myWriteBoard(login_id));
		
	}


	private void f_select_myInfo() {
		ClientView.print_client(clientService.select_myInfo(login_id));
		
	}


	//2.담당자 변경
	private void f_update_manager() {
		// TODO Auto-generated method stub
		ClientCompanyDTO dto = new ClientCompanyDTO();
		
		System.out.println("변경된 담당자명을 입력해주세요 >>");
		String manager = sc.next();
		
		dto.setClient_company_id(login_id);
		dto.setClient_manager(manager);
		
		ClientCompanyView.print_client(clientService.update_manager(dto));
		
	}
	
	//3.게시판 추가
	
	private void f_insert_board() {
		// 2. 게시판 추가
		BoardDTO dto = new BoardDTO();

		System.out.println("제목을 적어주세요 >>");
		String title = sc.next();
		System.out.println("내용을 적어주세요 >>");
		String content = sc.next();
		System.out.println("담당 직원을 적어주세요 >>");
		String emp_id = sc.next();
		
		dto.setClient_company_id(login_id);
		dto.setTitle(title);
		dto.setContent(content);
		dto.setEmployee_id(emp_id);
		BoardView.print_board(boardService.insert(dto));
		
	}
	
	
	//3. 나의 상품 보기
	private void f_select_LeftDate() {
		// TODO Auto-generated method stub
		SellProgramView.print_sellProgram(sellProgramService.select_LeftDate(login_id));
	}
	
	
}
