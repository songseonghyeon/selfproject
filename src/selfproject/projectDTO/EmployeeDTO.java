package selfproject.projectDTO;

import java.sql.Date;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter@Setter
@ToString
public class EmployeeDTO {
	private String employee_id;
	private String employee_name;
	private int work_count;
	private Date hire_date;
	private String retire;
	private String position;
	private int assigned_product_count;
}
