package selfproject.projectDTO;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter@Setter
@ToString
public class ClientCompanyDTO {
	private String client_company_id;
	private String client_company_name;
	private String client_manager;
	private int work_count;
}
