package selfproject.projectDTO;

import java.sql.Date;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter@Setter
@ToString
public class BoardDTO {
	private int board_key;
	private String client_company_id;
	private String title;
	private String content;
	private String employee_id;
	private Date when_date;
	private String complete_flag;
}
