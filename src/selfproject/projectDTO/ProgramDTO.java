package selfproject.projectDTO;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter@Setter
@ToString
public class ProgramDTO {
	 private String program_id;
	 private String program_name;
	 private int price;
	 private String version;
}
