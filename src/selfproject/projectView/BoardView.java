package selfproject.projectView;

import java.util.List;

import selfproject.projectDTO.BoardDTO;
import selfproject.projectDTO.ClientCompanyDTO;
import selfproject.projectDTO.ProgramDTO;

public class BoardView {
	public static void menu() {
		System.out.println("-----작업 선택");
		System.out.println("1.게시판 조회 2.게시판 추가");
		System.out.println("3.게시판 완료하기 4.게시판 삭제");
		System.out.println("99.종료");
		System.out.println("------------");
		System.out.print("작업선택>> ");
	}
	
	
	public static void selectAll_board(List<BoardDTO> listDto) {
		// 1.게시판 조회
		for(BoardDTO dto:listDto) {
			System.out.println(dto);
		}
	}


	public static void print_board(String insert) {
		System.out.println(insert);
	}
	
	public static void print_board(List<String> str_list) {
		for(String data:str_list) {
			System.out.println(data);
		}
	}
	
}
