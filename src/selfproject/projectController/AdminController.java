package selfproject.projectController;

import java.sql.Date;
import java.util.Scanner;

import selfproject.common.ControllerInterface;
import selfproject.projectDTO.ClientCompanyDTO;
import selfproject.projectDTO.EmployeeDTO;
import selfproject.projectDTO.ProgramDTO;
import selfproject.projectDTO.SellProgramDTO;
import selfproject.projectService.BoardService;
import selfproject.projectService.ClientCompanyService;
import selfproject.projectService.EmployeeService;
import selfproject.projectService.ProgramService;
import selfproject.projectService.SellProgramService;
import selfproject.projectView.AdminView;
import selfproject.projectView.BoardView;
import selfproject.projectView.ClientCompanyView;
import selfproject.projectView.EmployeeView;
import selfproject.projectView.ProgramView;
import selfproject.projectView.SellProgramView;
import selfproject.util.DateUtil;

public class AdminController implements ControllerInterface {

	Scanner sc = new Scanner(System.in);
	EmployeeService empService = new EmployeeService();
	ProgramService programService = new ProgramService();
	ClientCompanyService clientService = new ClientCompanyService();
	BoardService boardService = new BoardService();
	SellProgramService sellProgramService = new SellProgramService();
	
	
	@Override
	public void execute(Scanner sc) {
		this.sc = sc;
		boolean isStop = false;
		while (!isStop) {
			AdminView.menu2();
			int job = sc.nextInt();
			System.out.println();
			switch (job) {
			case 1 -> {
				f_selectAll_employee();// 1.전체 직원 조회
			}
			case 2-> {
				f_insert_employee(); // 2. 직원 추가
			}
			case 3->{f_selectAll_program();}//3. 상품 조회
			case 4->{f_insert_program();}//4. 상품 추가
			case 5->{f_selectAll_client();}//5. 고객사 모두 조회
			case 6->{f_insert_client();}//6. 고객사 추가
			case 7->{f_selectAll_sellProgram();}//7. 판매리스트 조회
			case 8->{f_insert_sellProgram();}//8. 판매리스트 추가
			case 9->{f_delete_board();}//9. 게시판 삭제
			case 99 -> {
				isStop = true;
			}
			default -> {
				System.out.println("작업없음!");
			}
			}
		}
		
		
	}

	private void f_selectAll_employee() {
		// 1.전체 직원 조회
		EmployeeView.selectAll_employee(empService.selectAll());
	}
	
	private void f_insert_employee() {
		// 2. 직원 추가
		EmployeeDTO dto = new EmployeeDTO();
		
		System.out.println("추가할 직원 id를 입력해주세요.");
		String id = sc.next();
		System.out.println("추가할 직원 이름을 입력해주세요.");
		String name = sc.next();
		System.out.println("추가할 직원 직급을 입력해주세요.");
		String position = sc.next();
		
		dto.setEmployee_id(id);
		dto.setEmployee_name(name);
		dto.setPosition(position);
		
		EmployeeView.print_employee(empService.insert(dto));
	}

	private void f_selectAll_program() {
		// 3. 상품 조회
		ProgramView.selectAll_program(programService.selectAll());
	}
	
	private void f_insert_program() {
		// 4. 상품 추가
		ProgramDTO dto = new ProgramDTO();

		System.out.print("추가할 상품id를 추가해주세요. >>");
		String id = sc.next();
		System.out.print("추가할 상품명을 추가해주세요. >>");
		String name = sc.next();
		System.out.print("추가할 상품 가격을 추가해주세요. >>");
		int price = sc.nextInt();
		System.out.print("추가할 상품 버전을 추가해주세요. >>");
		String version = sc.next();
		dto.setProgram_id(id);
		dto.setProgram_name(name);
		dto.setPrice(price);
		dto.setVersion(version);

		ProgramView.insert_price(programService.insertAll(dto));
	}
	
	private void f_selectAll_client() {
		// 5. 고객사 모두 조회
		ClientCompanyView.selectAll_client(clientService.selectAll());
	}
	
	
	private void f_insert_client() {
		// 고객사 추가
		
		ClientCompanyDTO dto = new ClientCompanyDTO();
		System.out.println("추가할 고객사 id 입력 : ");
		String id = sc.next();
		System.out.println("추가할 고객사명 입력 : ");
		String name = sc.next();
		System.out.println("추가할 담당자명 입력 : ");
		String manager = sc.next();
		
		dto.setClient_company_id(id);
		dto.setClient_company_name(name);
		dto.setClient_manager(manager);
		
		ClientCompanyView.print_client(clientService.insert(dto));
		
	}
	
	private void f_delete_board() {
		// 6. 게시판 삭제
		BoardView.print_board(boardService.delete());
	}
	
	private void f_selectAll_sellProgram() {
		// 7. 판매리스트 조회
		SellProgramView.selectAll_sellProgram(sellProgramService.selectAll());
	}
	
private void f_insert_sellProgram() {
		//8. 판매리스트 추가
		SellProgramDTO dto = new SellProgramDTO();
		ProgramDTO prodto = new ProgramDTO();
		
		System.out.println("추가할 판매 리스트 id >>");
		int sell_id = sc.nextInt();
		System.out.println("추가할 판매 회사 id >>");
		String company_id = sc.next();
		System.out.println("추가할 판매 상품 id >>");
		String program_id = sc.next();
		System.out.println("관리 직원 id >> ");
		String employee_id = sc.next();
		System.out.println("총 상품 수량 >>");
		int amount = sc.nextInt();
		System.out.println("계약 종료 일자");
		Date eos = DateUtil.convertSQLDate(sc.next());
		
		dto.setSell_id(sell_id);
		dto.setClient_company_id(company_id);
		dto.setProgram_id(program_id);
		dto.setEmployee_id(employee_id);
		dto.setPrice_count(amount);
		dto.setEos(eos);
		
		prodto.setProgram_id(program_id);
		
		SellProgramView.print_sellProgram(sellProgramService.insert(dto));
		
	}
	
	
}
