package selfproject.projectView;

import java.util.List;

import selfproject.projectDTO.ProgramDTO;

public class ProgramView {

	public static void menu() {
		System.out.println("-----작업 선택");
		System.out.println("1.모두조회 2.상품 추가 99.종료");
		System.out.println("------------");
		System.out.print("작업선택>> ");
	}

	public static void selectAll_program(List<String> listDto) {
		// 1.상품모두선택
		for(String dto:listDto) {
			System.out.println(dto);
		}
	}

	public static void insert_price(String insertAll) {
		// TODO Auto-generated method stub
		System.out.println(insertAll);
	}
}
