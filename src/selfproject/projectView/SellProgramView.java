package selfproject.projectView;

import java.util.List;

import selfproject.projectDTO.SellProgramDTO;

public class SellProgramView {
	public static void menu() {
		System.out.println("-----작업 선택");
		System.out.println("1.판매리스트 조회 2. 판매리스트 추가");
		System.out.println("3.상품 남은 기간 4.판매리스트 수정 99.종료");
		System.out.println("------------");
		System.out.print("작업선택>> ");
	}
	
	
	public static void selectAll_sellProgram(List<String> listDto) {
		// 1.판매리스트 조회
		for(String dto:listDto) {
			System.out.println(dto);
		}
	}


	public static void print_sellProgram(String insert) {
		System.out.println(insert);
	}
	
	public static void print_sellProgram(List<String> list_price) {
		for(String data:list_price) {
			System.out.println(data);
		}
	}
	
}
