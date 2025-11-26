package selfproject.projectDTO;

import java.sql.Date;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter@Setter
@ToString
public class SellProgramDTO {
	private int sell_id;
	private String client_company_id;
	private String program_id;
	private String employee_id;
	private int price_count;
	private String current_flag;
	private Date eos;
}
