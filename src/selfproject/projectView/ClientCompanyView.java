package selfproject.projectView;

import java.util.List;

import selfproject.projectDTO.ClientCompanyDTO;
import selfproject.projectDTO.ProgramDTO;

public class ClientCompanyView {
	public static void menu() {
		System.out.println("-----작업 선택");
		System.out.println("1.고객사 모두조회 2.고객사 추가 ");
		System.out.println("3.담당자 변경 99.종료");
		System.out.println("------------");
		System.out.print("작업선택>> ");
	}
	
	
	public static void selectAll_client(List<String> listDto) {
		// 1.고객사 모두조회
		for(String dto:listDto) {
			System.out.println(dto);
		}
	}


	public static void print_client(String insert) {
		System.out.println(insert);
	}
	
	
	
}
