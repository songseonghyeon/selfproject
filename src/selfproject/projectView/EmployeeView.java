package selfproject.projectView;

import java.util.List;

import selfproject.projectDTO.BoardDTO;
import selfproject.projectDTO.ClientCompanyDTO;
import selfproject.projectDTO.EmployeeDTO;
import selfproject.projectDTO.ProgramDTO;

public class EmployeeView {
	
	public static void menu1() {
		System.out.println("1.로그인");
	}
	
	public static void menu2() {
		System.out.println("\n------직원 페이지-----");
		System.out.println("1.나의 정보 2.남은 할일 개수");
		System.out.println("3.업무요청 확인 4. 업무요청 완료하기");
		System.out.println("99.로그아웃");
		System.out.println("--------------");
		System.out.print("작업선택>> ");
	}
	
	
	public static void menu() {
		System.out.println("-----작업 선택");
		System.out.println("1.전체 직원 조회 2.직원 추가");
		System.out.println("3.처리할 일 조회");
		System.out.println("99.종료");
		System.out.println("------------");
		System.out.print("작업선택>> ");
	}
	
	
	public static void selectAll_employee(List<String> listDto) {
		// 1.직원 모두 선택
		for(String dto:listDto) {
			System.out.println(dto);
		}
	}


	public static void print_employee(String insert) {
		System.out.println(insert);
	}
	public static void select_myBoard(List<String> arr) {
		// 1.직원 모두 선택
		for(String data:arr) {
			System.out.println(data);
		}
	}
}
