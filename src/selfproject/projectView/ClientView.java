package selfproject.projectView;

import java.util.List;

public class ClientView {

	public static void menu1() {
		System.out.println("1.로그인");
	}
	
	public static void menu2() {
		System.out.println();
		System.out.println("\n\n------고객 페이지-----");
		System.out.println("1.나의 정보 2.담당자 변경");
		System.out.println("3.업무요청 추가 4.내가 쓴 업무요청 보기");
		System.out.println("5.상품별 남은 기간");
		System.out.println("99.로그아웃");
		System.out.print("선택해주세요 >>");
	}
	
	
	public static void print_client(String insert) {
		//2.담당당자 변경 ---> 건 수정
		System.out.println(insert);
	}
	
	public static void print_board(String insert) {
		//3.게시판 추가 ---> 건 추가
		System.out.println(insert);
	}
	
	
	public static void print_sellProgram(List<String> list_price) {
		//5.상품별 남은 기간
		for(String data:list_price) {
			System.out.println(data);
		}
	}
	
}
