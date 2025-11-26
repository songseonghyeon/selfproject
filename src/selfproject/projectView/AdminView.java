package selfproject.projectView;

import java.util.List;

import selfproject.projectDTO.BoardDTO;
import selfproject.projectDTO.ClientCompanyDTO;
import selfproject.projectDTO.EmployeeDTO;
import selfproject.projectDTO.ProgramDTO;
import selfproject.projectDTO.SellProgramDTO;

public class AdminView {
	public static void menu1() {
		System.out.println("1.관리자 로그인 99.뒤로가기");
	}
	
	public static void menu2() {
		System.out.println("\n\n------관리자 페이지-----");
		System.out.println("1.직원 조회 2.직원 추가");
		System.out.println("3.상품 조회 4.상품 추가");
		System.out.println("5.고객사 모두 조회 6.고객사 추가");
		System.out.println("7.판매리스트 조회 8.판매리스트 추가");
		System.out.println("9. 게시판 삭제 99.처음으로");
		System.out.print("선택해주세요 >>");
	}
	
	public static void selectAll_employee(List<EmployeeDTO> listDto) {
		// 1.직원 조회
		for(EmployeeDTO dto:listDto) {
			System.out.println(dto);
		}
	}
	
	public static void print_employee(String insert) {
		//2. 직원 추가 -> message 출력
		System.out.println(insert);
	}
	
	public static void selectAll_program(List<ProgramDTO> listDto) {
		// 3.상품모두선택
		for(ProgramDTO dto:listDto) {
			System.out.println(dto);
		}
	}
	
	public static void insert_price(String insertAll) {
		// 4. 상품 추가 -> message 출력
		System.out.println(insertAll);
	}
	
	public static void selectAll_client(List<ClientCompanyDTO> listDto) {
		// 5.고객사 모두조회
		for(ClientCompanyDTO dto:listDto) {
			System.out.println(dto);
		}
	}
	
	public static void selectAll_sellProgram(List<SellProgramDTO> listDto) {
		// 6.판매리스트 조회
		for(SellProgramDTO dto:listDto) {
			System.out.println(dto);
		}
	}

	public static void print_sellProgram(String insert) {
		// 7.판매리스트 추가
		System.out.println(insert);
	}
	
	public static void print_board(String insert) {
		//8. 게시판 삭제 -> message 출력
		System.out.println(insert);
	}
}
